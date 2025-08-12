using System.Text.RegularExpressions;

namespace VipersECommerceApi.Extensions;

public static class StringExtensions
{
    private readonly static Regex _nameRegex = new Regex(@"^[a-zA-Z ]+$");
    private readonly static Regex _emailRegex = new Regex(@"^([a-zA-Z0-9_\-\.]+)@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.)|(([a-zA-Z0-9\-]+\.)+))([a-zA-Z]{2,4}|[0-9]{1,3})(\]?)$");

    public static bool IsAnValidName(this string name)
    {
        return _nameRegex.IsMatch(name);
    }

    public static bool IsAnValidEmail(this string email)
    {
        return _emailRegex.IsMatch(email);
    }
}