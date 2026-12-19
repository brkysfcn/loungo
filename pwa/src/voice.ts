/**
 * Voice search button. In the Loungo Android app the app runs the system speech recognizer
 * (JS bridge `LoungoApp.startVoice()`); elsewhere (iPhone Safari) the address field is focused
 * and the user dictates with the keyboard's microphone.
 */
export type VoiceMode = 'app' | 'keyboard';

export function voiceMode(bridge: { startVoice?: unknown } | null | undefined): VoiceMode {
  return bridge && typeof bridge.startVoice === 'function' ? 'app' : 'keyboard';
}

/** Cleans the recognizer result; empty means "do nothing". */
export function voiceQuery(text: unknown): string {
  return typeof text === 'string' ? text.trim() : '';
}
