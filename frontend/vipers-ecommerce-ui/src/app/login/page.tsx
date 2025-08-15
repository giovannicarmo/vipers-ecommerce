"use client";

import React, { useState } from "react";
import { UserType } from "../../types/UserType";
import { customerLogin } from "@/services/VipersApiService";
import { AxiosError } from "axios";
import { useUserStore } from "@/store/userStore";
import Image from "next/image";

export default function LoginPage() {
  const userErrorsInitialState: UserType = { name: "", email: "" };

  const { user, login } = useUserStore();

  const [name, setName] = useState("");
  const [email, setEmail] = useState("");
  const [errors, setErrors] = useState<UserType>(userErrorsInitialState);
  const [submitted, setSubmitted] = useState(false);
  const [loading, setLoading] = useState(false);

  const validate = () => {
    const newErrors: UserType = { ...userErrorsInitialState };
    if (!name.trim()) {
      newErrors.name = "Name is required.";
    }
    if (!email.trim()) {
      newErrors.email = "Email is required.";
    } else if (!/^[A-Z0-9._%+-]+@[A-Z0-9.-]+\.[A-Z]{2,}$/i.test(email.trim())) {
      newErrors.email = "Invalid email address.";
    }
    return newErrors;
  };

  const handleSubmit = async (e: React.FormEvent<HTMLFormElement>) => {
    console.log("Submitting form with values:", { name, email });
    e.preventDefault();
    setLoading(true);

    const validationErrors = validate();
    setErrors(validationErrors);

    if (Object.values(validationErrors).every((error) => error === "")) {
      await customerLogin({ name, email })
        .then((user) => {
          login(user);
          setSubmitted(true);
        })
        .catch((error: AxiosError) => {
          console.error("Error logging in:", error);
          setErrors({
            name: "",
            email: error.response
              ? `${error.response?.statusText}: ${error.response?.data}`
              : error.message.toString(),
          });
        })
        .finally(() => setLoading(false));
    }
  };

  const redirectToHome = () => {
    setTimeout(() => {
      window.location.href = "/";
    }, 1000);
  };

  if (submitted || user) {
    redirectToHome();
    return (
      <div style={{ maxWidth: 400, margin: "2rem auto", textAlign: "center" }}>
        <h2>Welcome, {name}!</h2>
        <p>You have successfully logged in.</p>
      </div>
    );
  }

  return (
    <>
      <div className="flex min-h-full flex-col justify-center px-6 py-12 lg:px-8">
        <div className="sm:mx-auto sm:w-full sm:max-w-sm">
          <Image
            src="/images/vipers-logo.png"
            alt="vipers-logo"
            width={100}
            height={100}
            className="mx-auto h-25 w-auto"
          />
          <h2 className="mt-10 text-center text-2xl/9 font-bold tracking-tight">
            Sign in to your account
          </h2>
        </div>

        <div className="mt-10 sm:mx-auto sm:w-full sm:max-w-sm">
          <form onSubmit={handleSubmit} noValidate className="space-y-6">
            <div>
              <div className="flex items-center justify-between">
                <label htmlFor="name" className="block text-sm/6 font-medium">
                  Name
                </label>
              </div>
              <div className="mt-2">
                <input
                  id="name"
                  name="name"
                  type="text"
                  value={name}
                  onChange={(e) => setName(e.target.value)}
                  required
                  autoComplete="name"
                  className="block w-full rounded-md px-3 py-1.5 text-base outline-1 -outline-offset-1 focus:outline-2 focus:-outline-offset-2 focus:outline-indigo-500 sm:text-sm/6"
                />
                {errors.name && (
                  <div style={{ color: "red", fontSize: "0.9rem" }}>
                    {errors.name}
                  </div>
                )}
              </div>
            </div>
            <div>
              <label htmlFor="email" className="block text-sm/6 font-medium">
                Email address
              </label>
              <div className="mt-2">
                <input
                  id="email"
                  name="email"
                  type="email"
                  value={email}
                  onChange={(e) => setEmail(e.target.value)}
                  required
                  autoComplete="email"
                  className="block w-full rounded-md px-3 py-1.5 text-base outline-1 -outline-offset-1 focus:outline-2 focus:-outline-offset-2 focus:outline-indigo-500 sm:text-sm/6"
                />
                {errors.email && (
                  <div style={{ color: "red", fontSize: "0.9rem" }}>
                    {errors.email}
                  </div>
                )}
              </div>
            </div>
            <div>
              <button
                type="submit"
                className="flex w-full justify-center rounded-md bg-indigo-500 px-3 py-1.5 text-sm/6 font-semibold hover:bg-indigo-400 focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-indigo-500"
                disabled={loading}
              >
                {loading ? "Signing in..." : "Sign in"}
              </button>
            </div>
          </form>
        </div>
      </div>
    </>
  );
}
