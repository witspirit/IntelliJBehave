package steps

import org.jbehave.core.annotations.Given

@Given("top level")
fun topLevel() {
}

class Outer {
    @Given("in class")
    fun inClass() {
    }

    class Nested {
        @Given("in nested class")
        fun inNestedClass() {
        }
    }

    companion object {
        @Given("in companion")
        fun inCompanion() {
        }
    }
}

object Single {
    @Given("in object")
    fun inObject() {
    }
}
