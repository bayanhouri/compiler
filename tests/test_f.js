
// =====================================================
// 1. IDENTIFIER
// =====================================================

// Ordinary identifiers
let name = 1;
let student = 2;
let student2026 = 3;
let _name = 4;
let $value = 5;

// Contextual keywords as identifiers
let async = 6;
let of = 7;
let static = 8;
let get = 9;
let set = 10;
let from = 11;
let as = 12;

// Unicode identifiers (if supported by Lexer)
// let café = 13;
// let فرح = 14;


// Invalid identifier cases - DO NOT UNCOMMENT
// let if = 1;
// let return = 2;
// let function = 3;
// let class = 4;


// =====================================================
// 2. FORMAL PARAMETERS
// =====================================================

// Empty parameters
function params1() {}

// One ordinary parameter
function params2(a) {}

// Multiple ordinary parameters
function params3(a, b, c) {}

// Default parameter
function params4(a = 10) {}

// Multiple default parameters
function params5(a = 1, b = 2) {}

// Ordinary + default parameters
function params6(a, b = 5) {}

// Default + ordinary parameter
function params7(a = 5, b) {}

// Rest parameter only
function params8(...args) {}

// Ordinary + Rest parameter
function params9(a, b, ...args) {}

// Array destructuring
function params10([a, b]) {}

// Object destructuring
function params11({name, age}) {}

// Nested array destructuring
function params12([a, [b, c]]) {}

// Destructuring with default value
function params13([a, b] = [1, 2]) {}

// Object destructuring with default value
function params14({name, age} = {}) {}


// Invalid parameter cases - DO NOT UNCOMMENT
// function badParams1(...args, x) {}
// function badParams2(...args = []) {}
// function badParams3(...a, ...b) {}
// function badParams4(,) {}
// function badParams5(a,, b) {}
// function badParams6(...[a, b]) {}


// =====================================================
// 3. FUNCTION BODY
// =====================================================

// Empty body
function body1() {}

// One statement
function body2() {
    let x = 5;
}

// Multiple statements
function body3() {
    let x = 5;
    let y = 10;
    return x + y;
}

// If statement
function body4() {
    if (true) {
        return 1;
    }
}

// If - Else
function body5() {
    if (true) {
        return 1;
    } else {
        return 0;
    }
}

// Loop
function body6() {
    for (let i = 0; i < 5; i++) {
        console.log(i);
    }
}

// While loop
function body7() {
    while (true) {
        break;
    }
}

// Nested blocks
function body8() {
    if (true) {
        if (false) {
            let x = 10;
        }
    }
}

// Function inside another function
function body9() {
    function inner() {
        return 5;
    }
    return inner();
}


// =====================================================
// 4. FUNCTION DECLARATION
// =====================================================

// Ordinary function
function normalFunction() {
    return 10;
}

// Function with parameters
function sum(a, b) {
    return a + b;
}

// Function with default parameters
function greet(name = "Farah") {
    return name;
}

// Function with Rest parameter
function collect(...items) {
    return items;
}

// Async function
async function loadData() {
    return 100;
}

// Async function with await
async function getData() {
    let result = await loadData();
    return result;
}

// Generator function
function* generateNumbers() {
    yield 1;
    yield 2;
    yield 3;
}

// Generator with yield*
function* generateAll() {
    yield* [1, 2, 3];
}

// Generator with parameters
function* generateRange(start, end) {
    yield start;
    yield end;
}

// Async Generator
async function* asyncGenerator() {
    yield 1;
    yield 2;
}

// Async Generator with parameters
async function* asyncGenerator2(a, b) {
    yield a;
    yield b;
}


// =====================================================
// 5. FUNCTION EXPRESSION
// =====================================================

// Anonymous function expression
let fn1 = function() {
    return 10;
};

// Named function expression
let fn2 = function calculate() {
    return 20;
};

// Function expression with parameters
let fn3 = function(a, b) {
    return a + b;
};

// Async function expression
let fn4 = async function() {
    return 30;
};

// Named async function expression
let fn5 = async function load() {
    return 40;
};

// Generator function expression
let fn6 = function* () {
    yield 1;
    yield 2;
};

// Named generator function expression
let fn7 = function* generate() {
    yield 3;
};

// Async generator function expression
let fn8 = async function* () {
    yield 4;
};


// =====================================================
// 6. ARROW FUNCTION
// =====================================================

// One parameter without parentheses
let arrow1 = x => x * 2;

// Multiple parameters
let arrow2 = (a, b) => a + b;

// No parameters
let arrow3 = () => 100;

// Expression body
let arrow4 = x => x + 10;

// Block body
let arrow5 = (a, b) => {
    let result = a + b;
    return result;
};

// Async arrow function
let arrow6 = async x => x * 2;

// Async arrow with parentheses
let arrow7 = async (a, b) => a + b;

// Async arrow with block body
let arrow8 = async () => {
    return 100;
};

// Arrow with default parameter
let arrow9 = (x = 10) => x;

// Arrow with Rest parameter
let arrow10 = (...args) => args;


// =====================================================
// 7. METHOD DEFINITION
// =====================================================

// Object with ordinary methods
let obj1 = {
    greet() {
        return "Hello";
    },

    sum(a, b) {
        return a + b;
    }
};

// Method with parameters
let obj2 = {
    calculate(x, y = 5) {
        return x + y;
    }
};

// Getter method
let obj3 = {
    get name() {
        return "Farah";
    }
};

// Setter method
let obj4 = {
    set name(value) {
        this._name = value;
    }
};

// Async method
let obj5 = {
    async load() {
        return 10;
    }
};

// Generator method
let obj6 = {
    *generate() {
        yield 1;
        yield 2;
    }
};

// Async generator method
let obj7 = {
    async *stream() {
        yield 1;
        yield 2;
    }
};

// Method with Rest parameter
let obj8 = {
    collect(...items) {
        return items;
    }
};


// =====================================================
// 8. IIFE - IMMEDIATELY INVOKED FUNCTION EXPRESSION
// =====================================================

// Ordinary IIFE
(function() {
    let x = 10;
})();

// IIFE with parameters
(function(a, b) {
    return a + b;
})(5, 10);

// Named IIFE
(function initialize() {
    let ready = true;
})();


// =====================================================
// 9. HIGHER-ORDER FUNCTIONS
// =====================================================

// Function receives another function
function execute(callback) {
    callback();
}

// Function returns another function
function createMultiplier(x) {
    return function(y) {
        return x * y;
    };
}

// Higher-order function with arrow function
let numbers = [1, 2, 3];

let doubled = numbers.map(x => x * 2);


// =====================================================
// INVALID CASES - KEEP COMMENTED
// These examples are expected to be rejected
// =====================================================

// Invalid: Missing function name in declaration
// function() {}

// Invalid: Missing parameter closing parenthesis
// function test(a, b {}

// Invalid: Missing function body opening brace
// function test() }

// Invalid: Rest parameter followed by another parameter
// function test(...args, x) {}

// Invalid: Rest parameter with default value
// function test(...args = []) {}

// Invalid: Multiple Rest parameters
// function test(...a, ...b) {}

// Invalid: Missing arrow function body
// let badArrow = x => ;

// Invalid: Missing arrow
// let badArrow2 = x y;

// Invalid: Getter with parameter
// let badObj = { get name(x) { return x; } };

// Invalid: Setter without parameter
// let badObj2 = { set name() {} };

// Invalid: Setter with multiple parameters
// let badObj3 = { set name(a, b) {} };

// Invalid: Missing method body
// let badObj4 = { greet() };

// Invalid: Anonymous function declaration
// function () { return 1; }
