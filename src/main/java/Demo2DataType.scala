object Demo2DataType {
  def main(args: Array[String]): Unit = {
    // 定义变量，变量有类型
    // 变量名称是age，值是32，类型是Int
    var age = 32
    // var 定义的变量可以改变
    age = age + 1
    println(age)

    // 定义变量，前面val，代表不可变
    val PI = 3.14
    println(PI)
  }

}
