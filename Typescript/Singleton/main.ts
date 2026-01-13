import {Counter} from './Counter';

const counter1 = Counter.getInstance();
counter1.increment();
counter1.increment();
console.log(`Counter 1 Count: ${counter1.getCount()}`); // Output: Counter 1 Count: 2

const counter2 = Counter.getInstance();
counter2.decrement();
console.log(`Counter 2 Count: ${counter2.getCount()}`); // Output: Counter 2 Count: 1
console.log(`Counter 1 Count after Counter 2 decrement: ${counter1.getCount()}`); // Output: Counter 1 Count after Counter 2 decrement: 1

console.log(`Are both counters the same instance? ${counter1 === counter2}`); // Output: true   