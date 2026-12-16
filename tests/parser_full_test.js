// Compact Full Test: Precedence, TA Q&A cases, Regex, Functions, Classes, Modules
import def, { a as b } from "./mod.js";

const of = 1_000_000n;
const msg = `hi ${`nested ${of}`}`;
const re = /ab+c/gi;
const div = 8 / 4 / 2;

const math = 1 + 2 * 3;
const pow = 2 ** 3 ** 2;
const cond = a ? 1 : b ? 2 : 3;
const ops = (a ?? b) || (c & d) | (e << 1);
const check = obj instanceof Object;

const add = (x, y) => x + y;
const hof = fn => x => fn(x);
(function () { return 1; })();

async function fetchItem(id = 0, ...rest) {
    return await load(id);
}

function* gen() {
    yield 1;
    yield* other();
}

class Box extends Base {
    #v = 0;
    constructor(v) { super(v); this.#v = v; }
    static create() { return new Box(1); }
    get val() { return this.#v; }
}

if (a) if (b) c = 1; else c = 2;
try {
    for (const k of [1, 2]) {
        if (k === 2) throw new Error("x");
    }
} catch (e) {}

export default Box;
