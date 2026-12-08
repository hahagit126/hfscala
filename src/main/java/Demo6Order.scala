object Demo6Order {
  def main(args: Array[String]): Unit = {
    // 定义数组
    val l = Array(1, 23, 2, 3, 45, 4, 5, 44, 6, 0, 7)

    // 冒泡排序（升序）
    var i = 0
    while (i < l.length - 1) {
      var j = 0
      var swapped = false
      while (j < l.length - 1 - i) {
        // 当前面的元素大于后面的元素时，交换位置
        if (l(j) > l(j + 1)) {
          val tem = l(j)
          l(j) = l(j + 1)
          l(j + 1) = tem
          swapped = true
        }
        j += 1
      }
      // 如果这一趟没有发生交换，说明已经完全有序，提前结束
      if (!swapped) i = l.length
      else i += 1
    }

    println(l.toList) // 输出: List(0, 1, 2, 3, 4, 5, 6, 7, 23, 44, 45)
  }
}