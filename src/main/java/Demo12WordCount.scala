import scala.io.Source

object Demo12WordCount {
  def main(args: Array[String]): Unit = {
    /**
     * 统计单词数量
     */
    // 1、读取文件
    val source = Source.fromFile("data/lines.txt")
    try {
      // 读取所有行，返回一个列表
      val lines: List[String] = source.getLines().toList

      // 2、将单词进行拆分，一行转化为多行（按逗号拆分，如需按空格可改为 line.split("\\s+")）
      val words: List[String] = lines.flatMap(line => line.split(","))

      // 3、按照单词进行分组
      val mapWords: Map[String, List[String]] = words.groupBy(word => word)

      // 4、循环计算每个单词数量
      for ((word, l) <- mapWords) {
        // 计算单词的数量
        val count: Int = l.length
        println(f"$word:$count")
      }

      println("=" * 100)

      // 5、通过 map 转换生成 (单词, 数量) 的 Map 结果
      val wordCount: Map[String, Int] = mapWords.map { kv =>
        // 获取当前循环的单词
        val word: String = kv._1
        // 计算单词的数量
        val count: Int = kv._2.length
        (word, count)
      }

      // 打印统计结果
      wordCount.foreach { case (word, count) =>
        println(s"$word -> $count")
      }
    } finally {
      source.close()
    }
  }
}