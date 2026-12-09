object Demo10Array {
  def main(args: Array[String]): Unit = {
    //定义数组
    val arr = Array[Int](1,2,3,4,5,6,7,8,9)
    //1、通过下标获取元素
    //下标从0开始
    println(arr(0))
    //2、通过下标修改值
    arr(0) = 100
    println(arr(0))

    println(arr.length)//数组长度
    println(arr.head)//第一个元素
    println(arr.last)//最后一个元素
    println(arr.contains(200))//判断是否保护元素

    //循环数组
    //1、for循环
    for (elem <- arr){
      println(elem)
    }
    println("="*10)

    //foreach 循环
    //foreach:需要一个‘参数为Int没有返回值的函数
    //（Int=>U)'作为参数
    arr.foreach((i: Int )=> println(i))
    println("="*10)
    //函数的参数类型可以省略
    arr.foreach(i => println(i))
    println("="*10)
    //参数名称可以使用下划线代替（参数只使用了一次）
    arr.foreach(println(_))


  }

}
