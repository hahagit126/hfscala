import scala.io.{BufferedSource, Source}

object Demo19SumScore {
  def main(args: Array[String]): Unit = {
    //统计每个学生的总分
    //1、读取数据
    val source: BufferedSource = Source.fromFile("data/score.csv")
    val lines: List[String] = source.getLines().toList

    //2、取出学号和分数
    val kvLines: List[IdScore] = lines
      .map(line => {
        val split: Array[String] = line.split(",")
        // 学号
        val id: String = split.head
        //分数
        val score: Int = split.last.toInt
        IdScore(id, score)
      })

    //3、按照学号进行分组
    val groupByLines: Map[String, List[IdScore]] = kvLines.groupBy(kv => kv.id)

    //4、计算总分
    //mapValues:只对value进行处理，key不变
    val sumScore: Map[String, Int] = groupByLines
      .mapValues(scores => scores.map(kv => kv.score).sum)

    sumScore.foreach(println)
  }
}

case class IdScore(id: String, score: Int)
