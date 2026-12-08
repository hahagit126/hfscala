object Demo7Function {
  def main(args: Array[String]): Unit = {
    // 1.函数的定义
    // 函数由名称、参数、返回值、函数体组成
    def add(i:Int,j:Int):Int = {
      return i + j
    }
    //2、函数的调用
    val x = add(100,20)
    println(x)
    //3、函数定义的简化
    //
    def add3(i:Int,j:Int):Int={
      i+j
    }
    def add1(i:Int,j:Int):Int = i+j
    //返回值类型可以省略
    def add2(i:Int,j:Int) = i+j
    //lambda表达式（匿名函数）
    val addFun = (i: Int,j:Int) => i+j
    println(addFun(1,2))

  }


}
