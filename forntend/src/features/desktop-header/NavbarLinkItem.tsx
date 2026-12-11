import { ReactNode } from "react";
import { NavLink, useMatch } from "react-router-dom";

interface Item {
  item: {
    id: number;
    title: string;
    path: string;
    activeIcon: ReactNode;
    notActiveIcon: ReactNode;
  };
}

function NavbarLinkItem({ item }: Item) {
  const isActive = useMatch(item.path);

  return (
    <li
      title={item.title}
      className={`w-10 h-10 p-2 rounded-full ${isActive ? "bg-amber-200" : "bg-amber-100"} hover:bg-amber-200 transition-all flex justify-center items-center cursor-pointer`}
    >
      <NavLink to={item.path}>
        {({ isActive }) => (isActive ? item.activeIcon : item.notActiveIcon)}
      </NavLink>
    </li>
  );
}

export default NavbarLinkItem;
