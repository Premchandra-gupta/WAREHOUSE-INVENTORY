# 🎨 UI/UX Showcase - Visual Guide

## 📱 Application Screens

### 1. Login Page
```
┌─────────────────────────────────────────────────────────────┐
│                                                             │
│                    ┌─────────────┐                          │
│                    │   📦 Icon   │                          │
│                    └─────────────┘                          │
│                                                             │
│              Warehouse Management                           │
│           Sign in to your account                           │
│                                                             │
│   ┌───────────────────────────────────────────────┐        │
│   │ 📧 Email Address                              │        │
│   │ admin@warehouse.com                           │        │
│   └───────────────────────────────────────────────┘        │
│                                                             │
│   ┌───────────────────────────────────────────────┐        │
│   │ 🔒 Password                                   │        │
│   │ ••••••••                                      │        │
│   └───────────────────────────────────────────────┘        │
│                                                             │
│   ┌───────────────────────────────────────────────┐        │
│   │           Sign In                             │        │
│   └───────────────────────────────────────────────┘        │
│                                                             │
│        Don't have an account? Sign Up                      │
│                                                             │
│   ┌───────────────────────────────────────────────┐        │
│   │ Demo Credentials:                             │        │
│   │ Email: admin@warehouse.com                    │        │
│   │ Password: admin123                            │        │
│   └───────────────────────────────────────────────┘        │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

### 2. Dashboard Page
```
┌─────────────────────────────────────────────────────────────┐
│ Sidebar │                 Dashboard                         │
├─────────┼───────────────────────────────────────────────────┤
│         │                                                   │
│ 📦 WH   │  Welcome back! Here's your warehouse overview.   │
│         │                                                   │
│ 👤 Admin│  ┌──────────┐ ┌──────────┐ ┌──────────┐ ┌─────┐ │
│ Admin   │  │ 📦 Total │ │ ⚠️ Low   │ │ 💰 Value │ │ 📈  │ │
│         │  │ Products │ │  Stock   │ │ $50,000  │ │ Top │ │
│ 🏠 Dash │  │   150    │ │    12    │ │          │ │  5  │ │
│ 📦 Inv  │  └──────────┘ └──────────┘ └──────────┘ └─────┘ │
│ 🛒 Ord  │                                                   │
│ ⚙️ Opt  │  ┌─────────────────────┐ ┌──────────────────┐   │
│         │  │  Stock Levels       │ │ Best Sellers     │   │
│ 🌙 Dark │  │  ┌─┐ ┌─┐ ┌─┐ ┌─┐   │ │    ╱╲            │   │
│ 🚪 Exit │  │  │█│ │█│ │█│ │█│   │ │   ╱  ╲           │   │
│         │  │  │█│ │█│ │█│ │█│   │ │  ╱    ╲          │   │
│         │  │  └─┘ └─┘ └─┘ └─┘   │ │ ╱      ╲         │   │
│         │  └─────────────────────┘ └──────────────────┘   │
│         │                                                   │
│         │  ┌─────────────────────────────────────────────┐ │
│         │  │ Recent Products                             │ │
│         │  ├──────┬────────┬───────┬────────┬──────────┤ │
│         │  │ ID   │ Name   │ Stock │ Price  │ Status   │ │
│         │  ├──────┼────────┼───────┼────────┼──────────┤ │
│         │  │ P001 │ Laptop │  50   │ $999   │ In Stock │ │
│         │  │ P002 │ Mouse  │  200  │ $29    │ In Stock │ │
│         │  └──────┴────────┴───────┴────────┴──────────┘ │
│         │                                                   │
└─────────┴───────────────────────────────────────────────────┘
```

### 3. Inventory Management Page
```
┌─────────────────────────────────────────────────────────────┐
│ Sidebar │         Inventory Management                      │
├─────────┼───────────────────────────────────────────────────┤
│         │                                                   │
│ 📦 WH   │  Manage your warehouse products    [+ Add Product]│
│         │                                                   │
│ 👤 Admin│  ┌───────────────────────────────────────────┐   │
│         │  │ 🔍 Search by name or ID...                │   │
│ 🏠 Dash │  └───────────────────────────────────────────┘   │
│ 📦 Inv  │                                                   │
│ 🛒 Ord  │  ┌─────────────────────────────────────────────┐ │
│ ⚙️ Opt  │  │ Products Table                              │ │
│         │  ├──────┬────────┬───────┬────────┬──────────┤ │
│ 🌙 Dark │  │ ID   │ Name   │ Stock │ Price  │ Actions  │ │
│ 🚪 Exit │  ├──────┼────────┼───────┼────────┼──────────┤ │
│         │  │ P001 │ Laptop │  50   │ $999   │ ✏️ 🗑️   │ │
│         │  │ P002 │ Mouse  │  200  │ $29    │ ✏️ 🗑️   │ │
│         │  │ P003 │ Keyboard│ 150  │ $79    │ ✏️ 🗑️   │ │
│         │  │ P004 │ Monitor│  75   │ $299   │ ✏️ 🗑️   │ │
│         │  │ P005 │ Headph │   5   │ $149   │ ✏️ 🗑️   │ │
│         │  └──────┴────────┴───────┴────────┴──────────┘ │
│         │                                                   │
└─────────┴───────────────────────────────────────────────────┘
```

### 4. Add/Edit Product Modal
```
┌─────────────────────────────────────────────────────────────┐
│                                                             │
│                  Add New Product                      ✕     │
│                                                             │
│   Product ID                                                │
│   ┌───────────────────────────────────────────────┐        │
│   │ P100                                          │        │
│   └───────────────────────────────────────────────┘        │
│                                                             │
│   Product Name                                              │
│   ┌───────────────────────────────────────────────┐        │
│   │ Wireless Mouse                                │        │
│   └───────────────────────────────────────────────┘        │
│                                                             │
│   Stock                          Price                      │
│   ┌──────────────────┐          ┌──────────────────┐       │
│   │ 150              │          │ 49.99            │       │
│   └──────────────────┘          └──────────────────┘       │
│                                                             │
│   Section                                                   │
│   ┌───────────────────────────────────────────────┐        │
│   │ A1 ▼                                          │        │
│   └───────────────────────────────────────────────┘        │
│                                                             │
│   ┌──────────────────┐          ┌──────────────────┐       │
│   │  Add Product     │          │     Cancel       │       │
│   └──────────────────┘          └──────────────────┘       │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

### 5. Orders Page
```
┌─────────────────────────────────────────────────────────────┐
│ Sidebar │              Orders                               │
├─────────┼───────────────────────────────────────────────────┤
│         │                                                   │
│ 📦 WH   │  Process and manage orders        [+ New Order]   │
│         │                                                   │
│ 👤 Admin│  ┌──────────┐ ┌──────────┐ ┌──────────┐         │
│         │  │ ✅ Comp  │ │ ❌ Failed│ │ 📦 Total │         │
│ 🏠 Dash │  │   45     │ │    3     │ │   48     │         │
│ 📦 Inv  │  └──────────┘ └──────────┘ └──────────┘         │
│ 🛒 Ord  │                                                   │
│ ⚙️ Opt  │  ┌─────────────────────────────────────────────┐ │
│         │  │ Order History                               │ │
│ 🌙 Dark │  ├──────────┬───────┬──────────┬──────────────┤ │
│ 🚪 Exit │  │ Order ID │ Items │ Status   │ Date         │ │
│         │  ├──────────┼───────┼──────────┼──────────────┤ │
│         │  │ ORD001   │   2   │ COMPLETE │ Dec 15, 2024 │ │
│         │  │ ORD002   │   3   │ COMPLETE │ Dec 15, 2024 │ │
│         │  │ ORD003   │   1   │ FAILED   │ Dec 15, 2024 │ │
│         │  └──────────┴───────┴──────────┴──────────────┘ │
│         │                                                   │
└─────────┴───────────────────────────────────────────────────┘
```

### 6. Optimization Page
```
┌─────────────────────────────────────────────────────────────┐
│ Sidebar │         Optimization Tools                        │
├─────────┼───────────────────────────────────────────────────┤
│         │                                                   │
│ 📦 WH   │  Advanced algorithms for warehouse optimization   │
│         │                                                   │
│ 👤 Admin│  ┌─────────────────────┐ ┌──────────────────┐   │
│         │  │ 🧭 Shortest Path    │ │ 📊 Range Query   │   │
│ 🏠 Dash │  │                     │ │                  │   │
│ 📦 Inv  │  │ Start: [A1 ▼]      │ │ Start: [0]       │   │
│ 🛒 Ord  │  │ End:   [C1 ▼]      │ │ End:   [5]       │   │
│ ⚙️ Opt  │  │                     │ │                  │   │
│         │  │ [Find Path]         │ │ [Execute Query]  │   │
│ 🌙 Dark │  │                     │ │                  │   │
│ 🚪 Exit │  │ Result:             │ │ Result:          │   │
│         │  │ A1 → B1 → C1        │ │ Total: 475 units │   │
│         │  │ Distance: 18m       │ │                  │   │
│         │  └─────────────────────┘ └──────────────────┘   │
│         │                                                   │
│         │  ┌─────────────────────────────────────────────┐ │
│         │  │ ⚡ Storage Optimization                     │ │
│         │  │                                             │ │
│         │  │ Optimize warehouse storage using Greedy     │ │
│         │  │ Algorithm for maximum space utilization.    │ │
│         │  │                                             │ │
│         │  │ [Run Storage Optimization]                  │ │
│         │  └─────────────────────────────────────────────┘ │
│         │                                                   │
└─────────┴───────────────────────────────────────────────────┘
```

## 🎨 Theme Comparison

### Light Theme
```
┌─────────────────────────────────────────────────────────────┐
│ Background:  #FFFFFF (White)                                │
│ Secondary:   #F9FAFB (Light Gray)                           │
│ Text:        #111827 (Dark Gray)                            │
│ Border:      #E5E7EB (Light Border)                         │
│ Primary:     #FF9900 (Orange)                               │
│                                                             │
│ ┌─────────────────────────────────────────────────┐        │
│ │ Clean, bright, professional appearance          │        │
│ │ Easy on the eyes in well-lit environments       │        │
│ │ Traditional business look                       │        │
│ └─────────────────────────────────────────────────┘        │
└─────────────────────────────────────────────────────────────┘
```

### Dark Theme
```
┌─────────────────────────────────────────────────────────────┐
│ Background:  #1F2937 (Dark Gray)                            │
│ Secondary:   #111827 (Darker Gray)                          │
│ Text:        #F9FAFB (Light Gray)                           │
│ Border:      #374151 (Dark Border)                          │
│ Primary:     #FF9900 (Orange)                               │
│                                                             │
│ ┌─────────────────────────────────────────────────┐        │
│ │ Modern, sleek, reduces eye strain               │        │
│ │ Perfect for low-light environments              │        │
│ │ Professional developer aesthetic                │        │
│ └─────────────────────────────────────────────────┘        │
└─────────────────────────────────────────────────────────────┘
```

## 📱 Responsive Design

### Desktop (> 768px)
```
┌─────────────────────────────────────────────────────────────┐
│ [Sidebar]  │  [Main Content - Full Width]                   │
│            │                                                 │
│ Navigation │  ┌──────┐ ┌──────┐ ┌──────┐ ┌──────┐          │
│ Links      │  │ Card │ │ Card │ │ Card │ │ Card │          │
│            │  └──────┘ └──────┘ └──────┘ └──────┘          │
│ User       │                                                 │
│ Profile    │  ┌─────────────────┐ ┌─────────────────┐      │
│            │  │   Chart 1       │ │   Chart 2       │      │
│ Theme      │  └─────────────────┘ └─────────────────┘      │
│ Toggle     │                                                 │
└─────────────────────────────────────────────────────────────┘
```

### Mobile (< 768px)
```
┌─────────────────────────┐
│ [☰] Warehouse           │
├─────────────────────────┤
│                         │
│ ┌─────────────────────┐ │
│ │ Card 1              │ │
│ └─────────────────────┘ │
│                         │
│ ┌─────────────────────┐ │
│ │ Card 2              │ │
│ └─────────────────────┘ │
│                         │
│ ┌─────────────────────┐ │
│ │ Chart               │ │
│ └─────────────────────┘ │
│                         │
│ ┌─────────────────────┐ │
│ │ Table               │ │
│ └─────────────────────┘ │
│                         │
└─────────────────────────┘
```

## 🎭 Component States

### Button States
```
Normal:    [  Add Product  ]  (Orange background)
Hover:     [  Add Product  ]  (Darker orange + lift)
Active:    [  Add Product  ]  (Pressed effect)
Disabled:  [  Add Product  ]  (Gray + no pointer)
Loading:   [  ⟳ Loading... ]  (Spinner animation)
```

### Input States
```
Normal:    ┌─────────────────┐
           │ Enter text...   │
           └─────────────────┘

Focus:     ┌─────────────────┐  (Orange border + shadow)
           │ Enter text...   │
           └─────────────────┘

Error:     ┌─────────────────┐  (Red border)
           │ Invalid input   │
           └─────────────────┘
           ⚠️ Error message
```

### Card States
```
Normal:    ┌─────────────────┐
           │   Card Content  │
           └─────────────────┘

Hover:     ┌─────────────────┐  (Lift + shadow)
           │   Card Content  │
           └─────────────────┘

Loading:   ┌─────────────────┐
           │   ⟳ Loading...  │
           └─────────────────┘
```

## 🔔 Notification Types

### Success Toast
```
┌─────────────────────────────────────┐
│ ✅ Product added successfully       │
└─────────────────────────────────────┘
```

### Error Toast
```
┌─────────────────────────────────────┐
│ ❌ Failed to load data              │
└─────────────────────────────────────┘
```

### Warning Toast
```
┌─────────────────────────────────────┐
│ ⚠️ Low stock alert                  │
└─────────────────────────────────────┘
```

### Info Toast
```
┌─────────────────────────────────────┐
│ ℹ️ Processing your request...       │
└─────────────────────────────────────┘
```

## 📊 Chart Visualizations

### Bar Chart (Stock Levels)
```
Stock Levels
┌─────────────────────────────────────┐
│ 300│                                 │
│    │     █                           │
│ 200│     █   █                       │
│    │ █   █   █   █                   │
│ 100│ █   █   █   █   █               │
│    │ █   █   █   █   █   █           │
│   0└─────────────────────────────────│
│     USB Mou Key Lam Mon Lap         │
└─────────────────────────────────────┘
```

### Pie Chart (Best Sellers)
```
Best Sellers
┌─────────────────────────────────────┐
│          ╱╲                          │
│         ╱  ╲                         │
│        ╱    ╲                        │
│       ╱  1   ╲                       │
│      ╱────────╲                      │
│     │    2    │                      │
│     │         │                      │
│     └─────────┘                      │
│                                      │
│ 1. USB Cable (40%)                   │
│ 2. Mouse (30%)                       │
│ 3. Keyboard (20%)                    │
│ 4. Laptop (10%)                      │
└─────────────────────────────────────┘
```

## 🎨 Color Usage Guide

### Primary Actions
```
Add Product:     #FF9900 (Orange)
Save Changes:    #FF9900 (Orange)
Submit Form:     #FF9900 (Orange)
```

### Secondary Actions
```
Cancel:          #6B7280 (Gray)
Back:            #6B7280 (Gray)
Close:           #6B7280 (Gray)
```

### Status Indicators
```
Success:         #10B981 (Green)
Warning:         #F59E0B (Yellow)
Danger:          #EF4444 (Red)
Info:            #3B82F6 (Blue)
```

### Badges
```
In Stock:        Green background
Low Stock:       Yellow background
Out of Stock:    Red background
Completed:       Green background
Failed:          Red background
Pending:         Yellow background
```

## 🎯 Interactive Elements

### Hover Effects
```
Cards:           Lift 2px + shadow
Buttons:         Darken + lift 1px
Links:           Underline + color change
Table Rows:      Background highlight
```

### Click Effects
```
Buttons:         Scale down 98%
Cards:           Ripple effect
Checkboxes:      Check animation
Radio:           Fill animation
```

### Loading States
```
Spinner:         Rotating circle
Skeleton:        Shimmer effect
Progress:        Animated bar
Pulse:           Fade in/out
```

## 📐 Spacing System

```
Component Padding:    1.5rem (24px)
Card Margin:          1.5rem (24px)
Button Padding:       0.625rem 1.25rem
Input Padding:        0.75rem
Grid Gap:             1.5rem (24px)
Section Margin:       2rem (32px)
```

## 🎨 Typography Scale

```
H1 (Page Title):      2rem (32px) - Bold
H2 (Section):         1.5rem (24px) - Bold
H3 (Card Title):      1.25rem (20px) - Semibold
Body:                 1rem (16px) - Regular
Small:                0.875rem (14px) - Regular
Tiny:                 0.75rem (12px) - Regular
```

---

**This UI design provides a modern, professional, and user-friendly experience! 🎨**
