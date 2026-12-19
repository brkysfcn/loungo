import { describe, it, expect } from 'vitest';
import { voiceMode, voiceQuery } from './voice';

describe('voice', () => {
  it('uses the app bridge when present', () => {
    expect(voiceMode({ startVoice: () => {} })).toBe('app');
  });
  it('falls back to keyboard dictation without a bridge', () => {
    expect(voiceMode(undefined)).toBe('keyboard');
    expect(voiceMode(null)).toBe('keyboard');
    expect(voiceMode({})).toBe('keyboard');
    expect(voiceMode({ startVoice: 1 })).toBe('keyboard');
  });
  it('trims and rejects empty results', () => {
    expect(voiceQuery('  hava durumu ')).toBe('hava durumu');
    expect(voiceQuery('   ')).toBe('');
    expect(voiceQuery(undefined)).toBe('');
    expect(voiceQuery(5)).toBe('');
  });
});
