import { useEffect } from "react";
import { QueryClient, QueryClientProvider } from "@tanstack/react-query";
import { ReactQueryDevtools } from "@tanstack/react-query-devtools";
import { createBrowserRouter, RouterProvider } from "react-router-dom";

import { Toaster } from "react-hot-toast";
import { useTheme } from "./store/themeStore.js";

import AppLayout from "./components/AppLayout.js";
import Menu from "./pages/Menu.js";
import Dashboard from "./pages/Dashboard.js";
import Notifications from "./pages/Notifications.js";
import Settings from "./pages/Settings.js";
import Cart from "./pages/Cart.js";
import Orders from "./pages/Orders.js";
import Favorites from "./pages/Favorites.js";
import Wallet from "./pages/Wallet.js";
import Address from "./pages/Address.js";
import Support from "./pages/Support.js";
import Order from "./pages/Order.js";
import Account from "./pages/Account.js";
import Notification from "./pages/Notification.js";
import Purchase from "./pages/Purchase.js";
import Item from "./pages/Item.js";
import Login from "./pages/Login.js";
import Signup from "./pages/Signup.js";

const queryClient = new QueryClient();

const router = createBrowserRouter([
  {
    element: <AppLayout />,
    children: [
      { path: "/", element: <Menu /> },
      { path: "/:itemName", element: <Item /> },

      { path: "/dashboard", element: <Dashboard /> },
      { path: "/favorites", element: <Favorites /> },
      { path: "/wallet", element: <Wallet /> },
      { path: "/address", element: <Address /> },
      { path: "/support", element: <Support /> },
      { path: "/account", element: <Account /> },

      { path: "/cart", element: <Cart /> },
      { path: "/purchase", element: <Purchase /> },

      { path: "/orders", element: <Orders /> },
      { path: "/orders/:orderId", element: <Order /> },

      { path: "/notifications", element: <Notifications /> },
      { path: "/notifications/:notificationId", element: <Notification /> },

      { path: "/settings", element: <Settings /> },

      { path: "/login", element: <Login /> },
      { path: "/signup", element: <Signup /> },
    ],
  },
]);

function App() {
  const { theme } = useTheme();

  useEffect(
    function () {
      if (theme === "dark") {
        document.documentElement.classList.add("dark");
      } else {
        document.documentElement.classList.remove("dark");
      }
    },
    [theme],
  );

  return (
    <QueryClientProvider client={queryClient}>
      {/* <ReactQueryDevtools initialIsOpen={false} /> */}
      <RouterProvider router={router} />
      <Toaster
        position="top-center"
        toastOptions={{
          className:
            "text-[0.65rem] !text-[#fffbeb] dark:!text-[#262626] !bg-[#262626] dark:!bg-[#fffbeb] font-semibold !rounded-lg",
        }}
      />
    </QueryClientProvider>
  );
}

export default App;
