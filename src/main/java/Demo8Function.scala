object Demo8Function {
  def main(args: Array[String]): Unit = {
    /**
     * 高阶函数（面向函数编程），将函数传来传去
     * 1、以函数作为参数：一个函数的参数也是函数
     * 2、以函数作为返回值：一个函数的返回值是函数
     */

    // 1、以函数作为参数

    /**
     * 如果需要将函数作为参数，函数需要有类型
     * 函数的类型：由函数的参数类型 + 返回值类型决定
     * 比如：abs 是一个参数为 Int、返回值为 Int 类型的函数（Int => Int）
     */
    def abs(i: Int): Int = {
      i * i
    }

    /**
     * 定义一个参数是函数的函数
     * Int => Int：代表函数类型，是一个参数为 Int、返回值为 Int 的函数
     */
    def fun(f: Int => Int): Unit = {
      // 调用传递进来的函数
      val i = f(100)
      println(s"i:$i")
    }

    // 调用 fun，传入一个参数为 Int、返回值为 Int 的函数
    fun(abs)

    // 传入一个 lambda 表达式：i => i * 2
    fun((i: Int) => {
      i * 2
    })

    // 简写形式：
    // 1) lambda 表达式的参数类型可以省略
    fun(i => {
      i * 2
    })
    // 2) 函数体只有一行时大括号可以省略
    fun(i => i * 2)
    // 3) 参数只使用一次时，参数名称可以使用下划线代替
    fun(_ * 2)

    // 2、以函数作为返回值

    /**
     * fun2 的返回值类型是一个函数类型
     * 是一个参数为 Int、返回值为 Int 类型的函数（Int => Int）
     */
    def fun2(i: Int): Int => Int = {
      def f(j: Int): Int = {
        i + j
      }
      // 返回一个函数（在 Scala 2.12 中加 _ 或直接写函数名均可）
      f
    }

    // 调用 fun2 返回一个函数
    val ff = fun2(100)
    // 调用返回的函数
    val a = ff(200)
    println(a)

    // 简写调用过程（柯里化调用）
    val b = fun2(1)(2)
    println(b)

    // 简化“函数作为返回值”的定义方式（柯里化函数）
    def fun3(i: Int)(j: Int): Int = {
      i + j
    }

    // 连续传递两次参数调用
    val c = fun3(200)(300)
    println(c)
  }
}