object Demo4IfElse {
  def main(args: Array[String]): Unit = {
    val age = 12

    if (age >= 18){
      println("成年")
    }else if(age < 18){
      println("未成年")
    }else{
      println("未知")
    }
  }

}
