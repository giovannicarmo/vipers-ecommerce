"use client";

import { useUser } from "@/contexts/UserContext";
import React from "react";
import { Menu, MenuButton, MenuItem, MenuItems } from "@headlessui/react";
import { UserCircleIcon } from "@heroicons/react/24/solid";

const UserMenu: React.FC = () => {
  const userContext = useUser();

  if (!userContext.user) {
    return (
      <Menu as="div" className="relative ml-3">
        <MenuItem>
          <button
            onClick={() => (window.location.href = "/login")}
            className="block w-full text-left px-4 py-2 text-sm text-gray-300 bg-transparent hover:bg-white/5 focus:outline-none border-1"
          >
            Login
          </button>
        </MenuItem>
      </Menu>
    );
  }

  return (
    <Menu as="div" className="relative ml-3">
      <MenuButton className="relative flex rounded-full focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-indigo-500">
        <UserCircleIcon
          aria-hidden="true"
          className="size-8 text-gray-300 hover:text-white"
        />
      </MenuButton>
      <MenuItems
        transition
        className="absolute right-0 z-10 mt-2 w-48 origin-top-right rounded-md bg-gray-800 py-1 outline -outline-offset-1 outline-white/10 transition data-closed:scale-95 data-closed:transform data-closed:opacity-0 data-enter:duration-100 data-enter:ease-out data-leave:duration-75 data-leave:ease-in"
      >
        <MenuItem>
          <a
            href="#"
            className="block px-4 py-2 text-sm text-gray-300 data-focus:bg-white/5 data-focus:outline-hidden"
          >
            Your profile
          </a>
        </MenuItem>
        <MenuItem>
          <a
            href="#"
            className="block px-4 py-2 text-sm text-gray-300 data-focus:bg-white/5 data-focus:outline-hidden"
          >
            Settings
          </a>
        </MenuItem>
        <MenuItem>
          <span
            onClick={() => userContext.logout()}
            className="block px-4 py-2 text-sm text-gray-300 data-focus:bg-white/5 data-focus:outline-hidden"
          >
            Sign out
          </span>
        </MenuItem>
      </MenuItems>
    </Menu>
  );
};

export default UserMenu;
