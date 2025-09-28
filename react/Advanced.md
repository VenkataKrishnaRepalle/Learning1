# React Advanced Guide (From Scratch to Advanced)

---

## Table of Contents
1. [Hooks](#hooks)
2. [Performance](#performance)
3. [State Management](#state-management)
4. [Testing](#testing)
5. [SSR & SSG](#ssr--ssg)
6. [TypeScript with React](#typescript-with-react)
7. [Advanced Patterns](#advanced-patterns)
8. [Accessibility](#accessibility)
9. [Deployment](#deployment)
10. [Security](#security)
11. [Top Interview Questions & Answers (Product Companies & FAANG/MAANG)](#top-interview-questions--answers-product-companies--faangmaang)

---

## Hooks

### Custom Hooks
Custom hooks are reusable functions that encapsulate React logic using built-in hooks. They help abstract stateful logic and side effects.
#### Example
```jsx
function useFetch(url) {
  const [data, setData] = useState(null);
  useEffect(() => {
    fetch(url).then(res => res.json()).then(setData);
  }, [url]);
  return data;
}
```
**Pros:** Reusability, separation of concerns.  
**Cons:** Can be overused, may hide complexity.

### useReducer
A hook for complex state logic, similar to Redux reducer pattern.
#### Example
```jsx
function reducer(state, action) {
  switch (action.type) {
    case 'increment': return { count: state.count + 1 };
    default: return state;
  }
}
const [state, dispatch] = useReducer(reducer, { count: 0 });
```
**Pros:** Manages complex state, predictable updates.  
**Cons:** More boilerplate for simple state.

### useMemo
Memoizes expensive calculations, runs only when dependencies change.
#### Example
```jsx
const result = useMemo(() => expensiveCalc(a, b), [a, b]);
```
**Pros:** Optimizes performance.  
**Cons:** Can be misused, adds complexity.

### useCallback
Memoizes callback functions to prevent unnecessary re-renders.
#### Example
```jsx
const handleClick = useCallback(() => doSomething(), [dep]);
```
**Pros:** Prevents unnecessary renders.  
**Cons:** Can be overused, increases cognitive load.

---

## Performance

### Memoization
Caching results of expensive operations to avoid recalculation.
- **Pros:** Improves performance.
- **Cons:** Can use more memory, adds complexity.

### React.memo
Higher-order component to memoize functional components.
#### Example
```jsx
const MyComponent = React.memo(function MyComponent(props) { ... });
```
- **Pros:** Prevents unnecessary re-renders.
- **Cons:** Only shallow prop comparison, may not help with deep objects.

### PureComponent
Class component that implements shallow prop/state comparison.
#### Example
```jsx
class MyComponent extends React.PureComponent { ... }
```
- **Pros:** Optimizes class components.
- **Cons:** Same shallow comparison limitation.

### Profiler
Built-in React tool to measure rendering performance.
#### Example
```jsx
<Profiler id="App" onRender={callback}>
  <App />
</Profiler>
```
- **Pros:** Identifies performance bottlenecks.
- **Cons:** For development only.

---

## State Management

### Redux
Popular library for global state management using actions and reducers.
#### Example
```js
const store = createStore(reducer);
<Provider store={store}><App /></Provider>
```
- **Pros:** Predictable state, middleware, devtools.
- **Cons:** Boilerplate, learning curve.

### Zustand
Minimal state management library using hooks.
#### Example
```js
const useStore = create((set) => ({ count: 0, inc: () => set(state => ({ count: state.count + 1 })) }));
```
- **Pros:** Simple, fast, less boilerplate.
- **Cons:** Less mature ecosystem.

### MobX
Reactive state management using observables.
#### Example
```js
const store = observable({ count: 0 });
```
- **Pros:** Automatic updates, less boilerplate.
- **Cons:** Magic can be confusing, debugging harder.

### Recoil
State management for React with atom/selectors.
#### Example
```js
const countState = atom({ key: 'count', default: 0 });
```
- **Pros:** Fine-grained state, easy to use with hooks.
- **Cons:** Newer, smaller ecosystem.

---

## Testing

### Jest
JavaScript testing framework for unit and integration tests.
#### Example
```js
test('adds', () => { expect(add(1,2)).toBe(3); });
```
- **Pros:** Fast, easy to use, snapshot testing.
- **Cons:** Can be slow for large suites.

### React Testing Library
Focuses on testing UI as users interact with it.
#### Example
```js
render(<Button />);
fireEvent.click(screen.getByText('Click'));
```
- **Pros:** Encourages best practices, easy to use.
- **Cons:** Limited to DOM testing.

### Enzyme
Testing utility for React components (less used with hooks).
#### Example
```js
const wrapper = shallow(<MyComponent />);
```
- **Pros:** Deep component testing.
- **Cons:** Not recommended for hooks, less maintained.

---

## SSR & SSG

### Next.js
Framework for SSR and SSG in React.
#### Example
```js
export async function getServerSideProps() { ... }
```
- **Pros:** SEO, fast initial load, API routes.
- **Cons:** More complex, server setup needed.

### Gatsby
Static site generator for React.
#### Example
```js
export const query = graphql`...`;
```
- **Pros:** Fast, optimized for static sites.
- **Cons:** GraphQL learning curve, plugin management.

### SSR (Server-Side Rendering)
Rendering React on the server for fast initial load and SEO.
- **Pros:** SEO, performance.
- **Cons:** Server complexity, hydration issues.

### SSG (Static Site Generation)
Pre-renders pages at build time.
- **Pros:** Fast, secure, scalable.
- **Cons:** Not suitable for highly dynamic content.

---

## TypeScript with React

### Typing Props, State, Hooks, Components
TypeScript adds static typing to React, improving reliability and maintainability.
#### Example
```tsx
type Props = { name: string };
function Welcome({ name }: Props) { ... }
```
- **Pros:** Type safety, better tooling, fewer bugs.
- **Cons:** Learning curve, more code.

---

## Advanced Patterns

### HOC (Higher-Order Components)
Functions that take a component and return a new component with added functionality.
#### Example
```js
function withLogger(Component) {
  return function Wrapped(props) {
    console.log('Render');
    return <Component {...props} />;
  };
}
```
- **Pros:** Reusability, separation of concerns.
- **Cons:** Can lead to wrapper hell, harder debugging.

### Render Props
Technique for sharing code using a prop whose value is a function.
#### Example
```js
<DataProvider render={data => <List data={data} />} />
```
- **Pros:** Flexible composition.
- **Cons:** Can lead to deeply nested code.

### Compound Components
Components that work together and share state via context.
#### Example
```js
<Tabs><Tab /><TabPanel /></Tabs>
```
- **Pros:** Flexible, declarative APIs.
- **Cons:** More setup, context required.

### Portals
Render children into a DOM node outside the parent hierarchy.
#### Example
```js
ReactDOM.createPortal(<Modal />, document.body);
```
- **Pros:** Useful for modals, tooltips.
- **Cons:** Can complicate event handling.

---

## Accessibility

### ARIA
Accessible Rich Internet Applications attributes for better accessibility.
#### Example
```jsx
<button aria-label="Close">X</button>
```
- **Pros:** Improves accessibility for screen readers.
- **Cons:** Must be used correctly.

### Keyboard Navigation
Ensure all interactive elements are keyboard accessible.
#### Example
```jsx
<button tabIndex={0}>Focusable</button>
```
- **Pros:** Essential for accessibility.
- **Cons:** Can be overlooked.

### Best Practices
- Use semantic HTML.
- Test with screen readers.
- Provide alt text for images.

---

## Deployment

### Build, Hosting, CI/CD, Environment Variables
- **Build:** Use `npm run build` to create optimized production bundle.
- **Hosting:** Deploy to Netlify, Vercel, AWS, etc.
- **CI/CD:** Automate tests and deployment with GitHub Actions, Jenkins, etc.
- **Environment Variables:** Store secrets/config in `.env` files.

#### Example
```bash
REACT_APP_API_URL=https://api.example.com
```
- **Pros:** Automates deployment, improves reliability.
- **Cons:** Setup complexity, environment management.

---

## Security

### XSS (Cross-Site Scripting)
Prevent injection of malicious scripts.
- **Best Practice:** Never dangerously set innerHTML unless necessary.

### CSRF (Cross-Site Request Forgery)
Protect against unauthorized actions.
- **Best Practice:** Use CSRF tokens for sensitive requests.

### Best Practices in React
- Validate and sanitize user input.
- Use HTTPS.
- Keep dependencies updated.
- Avoid exposing sensitive data in client code.

---

## Top Interview Questions & Answers (Product Companies & FAANG/MAANG)

### 1. What is a custom hook and why use it?
**Answer:** Reusable function for stateful logic using hooks; improves code reuse and separation.

### 2. How does useReducer differ from useState?
**Answer:** useReducer is for complex state logic, similar to Redux; useState is for simple state.

### 3. What is React.memo and when should you use it?
**Answer:** Memoizes functional components to prevent unnecessary re-renders; use for performance optimization.

### 4. How does Redux work in React?
**Answer:** Central store, actions, reducers; components connect to store via Provider and hooks.

### 5. How do you test React components?
**Answer:** Use Jest for unit/integration, React Testing Library for UI, Enzyme for deep component testing.

### 6. What is SSR and SSG?
**Answer:** SSR renders on server for SEO/performance; SSG pre-renders at build time for static sites.

### 7. How do you type React components with TypeScript?
**Answer:** Use interfaces/types for props, state, hooks, and annotate components.

### 8. What is a Higher-Order Component?
**Answer:** Function that adds behavior to a component by wrapping it.

### 9. How do you ensure accessibility in React apps?
**Answer:** Use semantic HTML, ARIA attributes, keyboard navigation, test with screen readers.

### 10. How do you secure a React app?
**Answer:** Prevent XSS/CSRF, validate input, use HTTPS, keep dependencies updated.

---

**Happy Learning React Advanced!**

