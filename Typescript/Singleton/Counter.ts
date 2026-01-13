export class Counter {
    public static instance: Counter;
    private count: number = 0;

    static getInstance(): Counter {
        if (!Counter.instance) {
            Counter.instance = new Counter();
        }
        return Counter.instance;
    }

    public increment(): void {
        this.count++;
    }

    public decrement(): void {
        this.count--;
    }

    public getCount(): number {
        return this.count;
    }

    public reset(): void {
        this.count = 0;
    }
}