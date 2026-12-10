import scala.collection.mutable
import scala.io.Source

object Demo16WordCount {
  def main(args: Array[String]): Unit = {
    /**
     * 统计单词的数量
     */
    //1、读取文件
    val source = Source.fromFile("data/lines.txt")
    //读取所有行，返回一个列表
    val lines: List[String] = source.getLines().toList

    //定义可变的map集合统计单词的数量
    val wordCount = mutable.HashMap[String, Int]()

    //2、循环统计单词的数量
    for (line <- lines) {
      //循环每行中的多个单词
      for (word <- line.split(",")) {
        //如果是第一次循环到这个单词，就存入一个1，后面就没次加1
        if (wordCount.contains(word)) {
          wordCount(word) += 1
        } else {
          wordCount(word) = 1
        }
      }
    }
    println(wordCount)
  }
}
