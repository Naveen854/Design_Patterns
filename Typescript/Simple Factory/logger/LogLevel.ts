
export const LogLevel = {
    DEBUG: "DEBUG",
    ERROR: "ERROR",
    INFO: "INFO"
} as const

export type LogLevel = typeof LogLevel[keyof typeof LogLevel]