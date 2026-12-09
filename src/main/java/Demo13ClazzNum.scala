import scala.io.{BufferedSource, Source}

object Demo13ClazzNum {
  def main(args: Array[String]): Unit = {
    //统计班级的人数
    //1、读取文件
    val source: BufferedSource = Source.fromFile("data/students.txt")
    val lines: List[String] = source.getLines().toList

    //2、取出班级字段
    //map:传入一行返回一行，循环的调用后面的函数处理列表中的数据
    val clazzs: List[String] = lines
      .map(line => line.split(",").last)

    //3、按照班级进行分组
    val clazzMap: Map[String, List[String]] = clazzs.groupBy(clazz => clazz)

    //4、统计班级的人数
    val clazzNum: Map[String, Int] = clazzMap.map(kv => {
      val clazz: String = kv._1
      //计算人数
      val num: Int = kv._2.length
      (clazz, num)
    })

    clazzNum.foreach(println)

    //计算每个班级男同学的人数
    //1、取出男同学的数据
    //filter：用于筛选数据，函数返回True保留数据，返回False过滤数据
    val filterStudents: List[String] = lines.filter(line => line.split(",")(3) == "男")

    filterStudents.foreach(println)
  }
}