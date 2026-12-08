object Demo5While {
  def main(args: Array[String]): Unit = {
    // 1、while循环
    var a = 0
    while (a <= 10){
      println("=")
      // 累加计算
      a += 1
    // 2、for循环
    val arr = List(1,2,3,4,5,6)
      //询价列表 i代表列表中的每一个元素
    for (i <- arr) {
      println(i)
    }
    }
  }

}
