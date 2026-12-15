// ---- Person 5 Test Cases: Classes & Modules -------------------------

// 1. Basic class, fields, private fields, constructor, methods
class Counter {
    label = "default";
    #count = 0;

    constructor(start = 0) {
        this.#count = start;
    }

    increment() {
        this.#count++;
    }

    get value() {
        return this.#count;
    }

    set value(v) {
        this.#count = v;
    }

    static zero() {
        return new Counter(0);
    }

    static {
        // static initialization block
        const init = 1;
    }

    ;
}

// 2. Inheritance (extends & super)
class NamedCounter extends Counter {
    constructor(name, start) {
        super(start);
        this.name = name;
    }

    async fetchValue() {
        return await super.value;
    }
}

// 3. Class expression (anonymous and named)
const MyBox = class {
    #secret = 42;
};

const NamedBox = class Box extends MyBox {
    read() {
        return this;
    }
};

// 4. Imports
import "./side-effect.js";
import React from "react";
import { useState, useEffect as effect } from "react";
import * as path from "path";
import DefaultExport, { helper, util as u } from "./utils.js";
import MainLib, * as Lib from "./lib.js";

// 5. Exports
export const PI = 3.14;
export function add(a, b) {
    return a + b;
}
export class PublicService {
    run() {}
}

export { PI as piValue, add };
export { helper, util as myUtil } from "./utils.js";
export * from "./other.js";
export * as otherModule from "./other.js";

export default class App {
    start() {}
}
