import test from 'node:test';
import assert from 'node:assert/strict';
import {
  buildSearchEntries,
  computeDecimalAge,
  filterSearchEntries,
  formatDecimalAge,
  isValidSafeUrl,
  mergePortfolioConfig,
  sanitizeAuthorName,
  validateInquiryForm,
} from './portfolioLogic';
import { DEFAULT_PORTFOLIO_CONFIG } from '../data/portfolioConfig';

test('computeDecimalAge calculates elapsed years accurately', () => {
  const birth = '2000-01-01T00:00:00.000Z';
  const now = Date.parse('2025-01-01T00:00:00.000Z');
  const age = computeDecimalAge(birth, now);
  assert.ok(age > 24.99 && age < 25.02);
  assert.equal(computeDecimalAge('not-a-date', now), 0);
});

test('formatDecimalAge returns tabular string with requested precision', () => {
  assert.equal(formatDecimalAge(20.254401854, 9), '20.254401854 yrs');
  assert.equal(formatDecimalAge(-3, 2), '0.00 yrs');
});

test('filterSearchEntries returns sections and case studies when query is blank', () => {
  const entries = buildSearchEntries(DEFAULT_PORTFOLIO_CONFIG);
  const defaults = filterSearchEntries(entries, '');
  assert.ok(defaults.some((item) => item.label === 'About'));
  assert.ok(defaults.some((item) => item.group === 'Case Studies'));
});

test('filterSearchEntries ranks exact and prefix matches first', () => {
  const entries = buildSearchEntries(DEFAULT_PORTFOLIO_CONFIG);
  const helmResults = filterSearchEntries(entries, 'helm');
  assert.equal(helmResults[0]?.group, 'Case Studies');
  assert.ok(helmResults[0]?.label.toLowerCase().includes('helm'));

  const drawResults = filterSearchEntries(entries, 'draw');
  assert.ok(drawResults.length >= 2);
});

test('validateInquiryForm enforces required fields and email format', () => {
  const invalid = validateInquiryForm({
    name: 'A',
    email: 'wrong-email',
    projectType: '',
    message: 'Too short',
  });
  assert.equal(invalid.valid, false);
  assert.ok(invalid.errors.name);
  assert.ok(invalid.errors.email);
  assert.ok(invalid.errors.projectType);
  assert.ok(invalid.errors.message);

  const valid = validateInquiryForm({
    name: 'Maya Patel',
    email: 'maya@studio.co',
    projectType: 'Design Engineering Role',
    message: 'We are hiring a founding design engineer for our new creative tool.',
  });
  assert.equal(valid.valid, true);
  assert.deepEqual(valid.errors, {});
});

test('sanitizeAuthorName falls back to Anonymous and trims length', () => {
  assert.equal(sanitizeAuthorName('   '), 'Anonymous');
  assert.equal(sanitizeAuthorName('  Elena   Rostova  '), 'Elena Rostova');
  assert.equal(sanitizeAuthorName('A'.repeat(40)).length, 28);
});

test('isValidSafeUrl blocks javascript URIs and allows https/mailto/relative', () => {
  assert.equal(isValidSafeUrl('https://example.com'), true);
  assert.equal(isValidSafeUrl('mailto:hello@example.com'), true);
  assert.equal(isValidSafeUrl('/resume.pdf'), true);
  assert.equal(isValidSafeUrl('javascript:alert(1)'), false);
});

test('mergePortfolioConfig safely merges partial overrides without losing defaults', () => {
  const merged = mergePortfolioConfig(DEFAULT_PORTFOLIO_CONFIG, {
    fullName: 'Rohan Kulkarni',
    email: 'not-valid',
    projects: [],
  });
  assert.equal(merged.fullName, 'Rohan Kulkarni');
  assert.equal(merged.email, DEFAULT_PORTFOLIO_CONFIG.email);
  assert.equal(merged.projects.length, DEFAULT_PORTFOLIO_CONFIG.projects.length);
});
