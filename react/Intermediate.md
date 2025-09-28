# React Intermediate Guide (From Scratch to Advanced)

---

## Table of Contents
1. [Props & State](#props--state)
2. [Lifecycle](#lifecycle)
3. [Forms](#forms)
4. [Lists & Keys](#lists--keys)
5. [Conditional Rendering](#conditional-rendering)
6. [Routing](#routing)
7. [Context API](#context-api)
8. [Refs](#refs)
9. [Error Boundaries](#error-boundaries)
10. [Code Splitting](#code-splitting)
11. [Top Interview Questions & Answers (Product Companies & FAANG/MAANG)](#top-interview-questions--answers-product-companies--faangmaang)

---

## Props & State

### Props Drilling
Passing data through many layers of components via props.
- **Pros:** Simple for small apps, explicit data flow.
- **Cons:** Tedious for deep trees, hard to maintain, leads to prop drilling.

### Lifting State Up
Moving state to the closest common ancestor to share between components.
- **Pros:** Centralizes state, enables sibling communication.
- **Cons:** Can make parent components bloated, may need Context API for large apps.

#### Example
```jsx
// Parent manages state, passes as props
function Parent() {
  const [value, setValue] = useState('');
  return <Child value={value} setValue={setValue} />;
}
```

---

## Lifecycle

### useEffect (Functional)
Runs side effects after render.
```jsx
useEffect(() => {
  // side effect
  return () => {
    // cleanup
  };
}, [dependencies]);
```
- **Pros:** Handles side effects, cleanup, dependencies.
- **Cons:** Can be confusing, risk of infinite loops if dependencies are wrong.

### Class Lifecycle Methods
- `componentDidMount`: Runs after first render.
- `componentWillUnmount`: Runs before component is removed.
- **Pros:** Clear lifecycle hooks.
- **Cons:** Only for class components, less flexible than hooks.

---

## Forms

### Controlled Components
Form elements controlled by React state.
```jsx
<input value={value} onChange={e => setValue(e.target.value)} />
```
- **Pros:** Full control, validation, predictable.
- **Cons:** More code, can be verbose.

### Uncontrolled Components
Form elements manage their own state, accessed via refs.
```jsx
<input ref={inputRef} />
```
- **Pros:** Less code, easier for simple forms.
- **Cons:** Harder to validate, less predictable.

### Validation & Libraries
- **Formik, React Hook Form:** Popular libraries for form state and validation.
- **Pros:** Simplifies complex forms, built-in validation.
- **Cons:** Adds dependencies, learning curve.

---

## Lists & Keys

### Rendering Lists
```jsx
{items.map(item => <li key={item.id}>{item.name}</li>)}
```
- **Pros:** Dynamic rendering, easy mapping.
- **Cons:** Must use unique keys, risk of bugs if keys are not unique.

### Keys
Unique identifier for each list item.
- **Pros:** Helps React track changes, improves performance.
- **Cons:** Using index as key can cause bugs in dynamic lists.

---

## Conditional Rendering

### Techniques
- `if` statements
- `&&` operator
- Ternary operator
- `switch` statements

#### Example
```jsx
{isLoggedIn ? <Dashboard /> : <Login />}
```
- **Pros:** Flexible, dynamic UI.
- **Cons:** Can get messy with complex conditions.

---

## Routing

### React Router
SPA navigation, nested routes, params, redirects.
```jsx
import { BrowserRouter, Route, Routes } from 'react-router-dom';
<BrowserRouter>
  <Routes>
    <Route path="/" element={<Home />} />
    <Route path="/about" element={<About />} />
  </Routes>
</BrowserRouter>
```
- **Pros:** Powerful navigation, supports nested routes, params.
- **Cons:** Adds dependency, learning curve for advanced features.

---

## Context API

### Context
Context is a way to share values (state, functions, etc.) between components without passing props through every level of the tree. It is derived from React's need to avoid prop drilling and provide global state.

#### How to Use
- Create a context: `const MyContext = React.createContext(defaultValue);`
- Use a Provider to wrap components and supply the value.
- Use Consumer or useContext to access the value in child components.

### Provider
The Provider component is used to supply a value to the context. All components inside the Provider can access this value.

#### Example
```jsx
const MyContext = React.createContext();
function App() {
  const [user, setUser] = useState('Alice');
  return (
    <MyContext.Provider value={{ user, setUser }}>
      <Profile />
    </MyContext.Provider>
  );
}
```

### Consumer
The Consumer component is used to read the context value. It requires a function as a child that receives the context value.

#### Example
```jsx
<MyContext.Consumer>
  {({ user }) => <div>User: {user}</div>}
</MyContext.Consumer>
```

### useContext
`useContext` is a React hook that allows functional components to access context values directly, without needing a Consumer.

#### Example
```jsx
function Profile() {
  const { user } = useContext(MyContext);
  return <div>User: {user}</div>;
}
```

#### How It Works
- The Provider sets the value for the context.
- Any component inside the Provider can access the value using Consumer or useContext.
- When the value changes, all consuming components re-render.

**Pros:**
- Avoids prop drilling.
- Centralizes global state.
- Easy access via useContext.

**Cons:**
- Can cause unnecessary re-renders if not optimized.
- Not suitable for all state (use for truly global/shared state).

---

## Refs

### useRef
`useRef` is a React hook that creates a mutable object which persists for the lifetime of the component. It is commonly used to access DOM nodes or store values that do not trigger re-renders.

#### Example
```jsx
function InputFocus() {
  const inputRef = useRef();
  function focusInput() {
    inputRef.current.focus();
  }
  return (
    <>
      <input ref={inputRef} />
      <button onClick={focusInput}>Focus Input</button>
    </>
  );
}
```

### forwardRef
`forwardRef` is a React function that allows you to pass a ref through a component to one of its children. This is useful for reusable components that need to expose a DOM node to their parent.

#### Example
```jsx
const MyInput = React.forwardRef((props, ref) => (
  <input ref={ref} {...props} />
));
function Parent() {
  const inputRef = useRef();
  return <MyInput ref={inputRef} />;
}
```

#### How It Works
- `useRef` creates a ref object.
- `forwardRef` allows a parent to pass a ref to a child component.
- The ref can be used to access the DOM node or store persistent values.

**Pros:**
- Direct DOM access for focus, animations, etc.
- Enables reusable components with ref forwarding.
- Persists values across renders without causing re-renders.

**Cons:**
- Can break React's declarative model if overused.
- Should be used sparingly and only when necessary.

---

## Error Boundaries

### Error Handling in React
Catch errors in component tree.
```jsx
class ErrorBoundary extends React.Component {
  componentDidCatch(error, info) {
    // handle error
  }
  render() {
    return this.props.children;
  }
}
```
- **Pros:** Prevents UI crashes, handles errors gracefully.
- **Cons:** Only works for class components, can't catch all errors (e.g., event handlers).

---

## Code Splitting

### React.lazy, Suspense, Dynamic Import
Lazy load components for performance.
```jsx
const LazyComponent = React.lazy(() => import('./LazyComponent'));
<Suspense fallback={<div>Loading...</div>}>
  <LazyComponent />
</Suspense>
```
- **Pros:** Improves performance, loads code on demand.
- **Cons:** Adds complexity, must handle loading states.

### Suspense
`Suspense` is a React component that lets you specify a loading fallback while waiting for lazy-loaded components or data to be ready. It works with `React.lazy` and other asynchronous resources.

#### Example
```jsx
const LazyComponent = React.lazy(() => import('./LazyComponent'));
function App() {
  return (
    <Suspense fallback={<div>Loading...</div>}>
      <LazyComponent />
    </Suspense>
  );
}
```

#### How It Works
- Wrap lazy-loaded components in `<Suspense>`.
- Specify a fallback UI to show while loading.
- When the component is loaded, Suspense renders it.

**Pros:**
- Improves user experience with loading states.
- Enables code splitting and lazy loading.

**Cons:**
- Only works with components loaded via `React.lazy` or compatible data fetching libraries.
- Must handle loading and error states carefully.

### Dynamic Import
Dynamic import is a JavaScript feature that allows you to load modules asynchronously. In React, it is used with `React.lazy` for code splitting.

#### Example
```jsx
const LazyComponent = React.lazy(() => import('./LazyComponent'));
```

#### How It Works
- The component is loaded only when needed (e.g., when rendered).
- Reduces initial bundle size and improves performance.

**Pros:**
- Loads code on demand.
- Reduces initial load time.

**Cons:**
- Adds complexity to codebase.
- Must handle loading and error states carefully.

---

## Top Interview Questions & Answers (Product Companies & FAANG/MAANG)

### 1. What is prop drilling and how do you avoid it?
**Answer:** Passing props through many layers; avoid with Context API or state management libraries.

### 2. What is the difference between controlled and uncontrolled components?
**Answer:** Controlled are managed by React state; uncontrolled use refs and manage their own state.

### 3. How does useEffect differ from lifecycle methods?
**Answer:** useEffect works in functional components, combines mount/update/unmount logic; lifecycle methods are for class components.

### 4. Why are keys important in lists?
**Answer:** Keys help React identify items for efficient updates; must be unique and stable.

### 5. How do you handle conditional rendering?
**Answer:** Use if, &&, ternary, or switch to show/hide UI based on state.

### 6. What is React Router and why use it?
**Answer:** Library for SPA navigation, supports nested routes, params, redirects.

### 7. How does Context API help with state management?
**Answer:** Provides global state, avoids prop drilling, easy access via useContext.

### 8. What are refs and when should you use them?
**Answer:** Refs access DOM nodes or persist values; use for focus, animations, or uncontrolled components.

### 9. What are error boundaries?
**Answer:** Components that catch errors in the tree, prevent UI crashes, only for class components.

### 10. How does code splitting improve performance?
**Answer:** Loads code on demand, reduces initial bundle size, uses React.lazy and Suspense.

---

**Happy Learning React Intermediate!**
