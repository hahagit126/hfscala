import scala.io.{BufferedSource, Source}

object Demo21MatchUse {
  def main(args: Array[String]): Unit = {
    // 1、读取数据（统计性别人数）
    val source: BufferedSource = Source.fromFile("data/students.txt")
    try {
      val lines: List[String] = source.getLines()
        .map(_.trim)
        .filter(_.nonEmpty)
        .toList

      // 2、解析数据
      val arrList: List[Array[String]] = lines.map(line => line.split(",").map(_.trim))

      // 3、通过模式匹配解析数据（过滤掉非 5 列的异常行，避免 MatchError）
      val students: List[(String, String, String, String, String)] = arrList.flatMap {
        case Array(id, name, age, sex, clazz) => Some((id, name, age, sex, clazz))
        case _ => None
      }

      // 4、按照性别分组（用 val sexs 接收结果）
      val sexs: Map[String, List[(String, String, String, String, String)]] = students.groupBy {
        case (_, _, _, sex, _) => sex
      }

      // 5、统计人数
      val sexNum: Map[String, Int] = sexs.map {
        case (sex, list) => (sex, list.length)
      }

      sexNum.foreach(println)
    } finally {
      source.close()
    }
  }
}