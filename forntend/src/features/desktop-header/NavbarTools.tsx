import { BsMoonStarsFill } from "react-icons/bs";
import Filter from "../../components/Filter";
import Search from "../../components/Search";
import { useFoods } from "../../hooks/useFoods";
import { RiSunLine } from "react-icons/ri";
import { useTheme } from "../../store/themeStore";

function NavbarTools() {
  const { data: foods } = useFoods();
  const { theme, toggleTheme } = useTheme();

  return (
    <div className="flex items-center ml-4 gap-1">
      <div
        className="w-10 h-10 p-2 rounded-full bg-amber-100 hover:bg-amber-200 transition-all flex justify-center items-center cursor-pointer"
        onClick={() => toggleTheme()}
      >
        {theme === "dark" ? (
          <BsMoonStarsFill size={30} color="#2c2c2c" />
        ) : (
          <RiSunLine size={30} color="#2c2c2c" />
        )}
      </div>
      <Search items={foods ?? []} />
      <Filter />
    </div>
  );
}

export default NavbarTools;
