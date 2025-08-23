package com.expedia.bookings.platformfeatures;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.p125lx.common.MapConstants;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes4.dex */
public class Money implements Serializable {
    public static final int F_ALWAYS_TWO_PLACES_AFTER_DECIMAL = 4;
    public static final int F_NO_DECIMAL = 1;
    public static final int F_NO_DECIMAL_IF_INTEGER_ELSE_TWO_PLACES_AFTER_DECIMAL = 2;
    public static final int F_ROUND_CEILING = 16;
    public static final int F_ROUND_HALF_UP = 8;
    public static final int F_WITH_SIGN = 32;
    private static HashMap<Integer, DecimalFormat> decimalFormatterCache = new HashMap<>();
    private static HashMap<Integer, NumberFormat> sFormats = new HashMap<>();
    public BigDecimal amount;
    public String currencyCode;
    public String currencySymbol;
    public String formattedPrice;
    public String formattedWholePrice;
    public BigDecimal roundedAmount;

    public Money() {
        this.amount = BigDecimal.ZERO;
    }

    private boolean canManipulate(Money money) {
        if (money == null || hasPreformatedMoney() || money.hasPreformatedMoney()) {
            return false;
        }
        return this.currencyCode == null || money.getCurrency() == null || this.currencyCode.equals(money.getCurrency());
    }

    private static DecimalFormat createDecimalFormat(BigDecimal bigDecimal, String str, String str2, boolean z14) {
        Currency money;
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getCurrencyInstance();
        try {
            money = getInstance(str);
        } catch (IllegalArgumentException unused) {
            money = null;
        }
        if (money == null) {
            return null;
        }
        decimalFormat.setCurrency(money);
        if (str2 == null || str2.isEmpty()) {
            setNegativePrefixSuffix(bigDecimal, decimalFormat, money.getSymbol());
        } else {
            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols();
            decimalFormatSymbols.setCurrencySymbol(str2);
            decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
            setNegativePrefixSuffix(bigDecimal, decimalFormat, str2);
        }
        if (z14) {
            decimalFormat.setMaximumFractionDigits(2);
            decimalFormat.setMinimumFractionDigits(2);
        } else {
            decimalFormat.setMaximumFractionDigits(0);
        }
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        return decimalFormat;
    }

    private static BigDecimal fixNegativeZeroAmount(BigDecimal bigDecimal, boolean z14) {
        if (bigDecimal.compareTo(BigDecimal.ZERO) >= 0) {
            return bigDecimal;
        }
        BigDecimal scale = z14 ? bigDecimal.setScale(2, 4) : bigDecimal.setScale(0, 4);
        return scale.doubleValue() == MapConstants.DEFAULT_COORDINATE ? scale.abs() : bigDecimal;
    }

    private static String formatAmountForItaly(DecimalFormat decimalFormat, BigDecimal bigDecimal) {
        String str = decimalFormat.format(bigDecimal);
        String currencySymbol = decimalFormat.getDecimalFormatSymbols().getCurrencySymbol();
        if (str.endsWith(currencySymbol)) {
            String[] strArrSplit = str.split("[\\s\\u00A0]+");
            if (strArrSplit.length > 1 && strArrSplit[1].matches(currencySymbol)) {
                boolean z14 = bigDecimal.compareTo(BigDecimal.ZERO) < 0;
                String str2 = strArrSplit[1] + " " + strArrSplit[0].replace(FlightsConstants.MINUS_OPERATOR, "");
                if (!z14) {
                    return str2;
                }
                return FlightsConstants.MINUS_OPERATOR + str2;
            }
        } else if (str.startsWith(decimalFormat.getNegativePrefix())) {
            if (!str.startsWith(decimalFormat.getNegativePrefix() + " ")) {
                return str.replace(decimalFormat.getNegativePrefix(), decimalFormat.getNegativePrefix() + " ");
            }
        }
        return str;
    }

    private static String formatRate(BigDecimal bigDecimal, String str, int i14) {
        if (bigDecimal.scale() <= 0) {
            i14 |= 1;
        }
        if ((i14 & 2) != 0) {
            i14 = 2;
        }
        int iHashCode = (str + i14).hashCode();
        Currency money = getInstance(str);
        DecimalFormat decimalFormat = (DecimalFormat) sFormats.get(Integer.valueOf(iHashCode));
        if (decimalFormat == null) {
            decimalFormat = (DecimalFormat) NumberFormat.getCurrencyInstance();
            if (money != null) {
                decimalFormat.setCurrency(money);
                decimalFormat.setMaximumFractionDigits(money.getDefaultFractionDigits());
                setNegativePrefixSuffix(bigDecimal, decimalFormat, money, FlightsConstants.MINUS_OPERATOR);
            }
            if ((i14 & 1) != 0) {
                decimalFormat.setMaximumFractionDigits(0);
            }
            sFormats.put(Integer.valueOf(iHashCode), decimalFormat);
        }
        if ((i14 & 4) != 0) {
            decimalFormat = (DecimalFormat) decimalFormat.clone();
            decimalFormat.setMaximumFractionDigits(2);
            decimalFormat.setMinimumFractionDigits(2);
        } else if ((i14 & 2) != 0) {
            decimalFormat = (DecimalFormat) decimalFormat.clone();
            decimalFormat.setMaximumFractionDigits(bigDecimal.stripTrailingZeros().scale() <= 0 ? 0 : 2);
        } else if ((i14 & 8) != 0) {
            bigDecimal = (i14 & 1) != 0 ? bigDecimal.setScale(0, 4) : bigDecimal.round(new MathContext(bigDecimal.precision() - bigDecimal.scale(), RoundingMode.HALF_UP));
        } else if ((i14 & 16) != 0) {
            bigDecimal = (i14 & 1) != 0 ? bigDecimal.setScale(0, 2) : bigDecimal.round(new MathContext(bigDecimal.precision() - bigDecimal.scale(), RoundingMode.CEILING));
        }
        if (money != null && decimalFormat.getMaximumFractionDigits() == 0 && bigDecimal.compareTo(BigDecimal.valueOf(-0.5d)) >= 0) {
            decimalFormat = (DecimalFormat) decimalFormat.clone();
            setNegativePrefixSuffix(bigDecimal, decimalFormat, money, "");
        }
        String strInsertSpaceAtGivenIndexFromStart = decimalFormat.format(bigDecimal);
        if (str.equals("EUR") && Locale.getDefault().equals(Locale.ITALY)) {
            strInsertSpaceAtGivenIndexFromStart = formatAmountForItaly(decimalFormat, bigDecimal);
        }
        if (str.equals("MXN")) {
            String strReplace = strInsertSpaceAtGivenIndexFromStart.replace("$", "").replace("MXN", "").replace("MX", "");
            if (strReplace.startsWith(FlightsConstants.MINUS_OPERATOR)) {
                strInsertSpaceAtGivenIndexFromStart = "-MXN$" + strReplace.replace(FlightsConstants.MINUS_OPERATOR, "");
            } else {
                strInsertSpaceAtGivenIndexFromStart = "MXN$" + strReplace;
            }
        }
        if (shouldHandleNegativePriceForNOPoSAndLocale(bigDecimal, str)) {
            strInsertSpaceAtGivenIndexFromStart = insertSpaceAtGivenIndexFromStart(3, strInsertSpaceAtGivenIndexFromStart);
        }
        if (bigDecimal.compareTo(BigDecimal.ZERO) <= 0 || (i14 & 32) == 0) {
            return strInsertSpaceAtGivenIndexFromStart;
        }
        return FlightsConstants.PLUS_OPERATOR + strInsertSpaceAtGivenIndexFromStart;
    }

    private static String formatRateWithCurrencySymbol(BigDecimal bigDecimal, String str, String str2, boolean z14) {
        int iHashCode = (Locale.getDefault().toString() + str + str2 + z14).hashCode();
        DecimalFormat decimalFormatCreateDecimalFormat = decimalFormatterCache.get(Integer.valueOf(iHashCode));
        if (decimalFormatCreateDecimalFormat == null) {
            decimalFormatCreateDecimalFormat = createDecimalFormat(bigDecimal, str, str2, z14);
            if (decimalFormatCreateDecimalFormat == null) {
                return bigDecimal.toString();
            }
            decimalFormatterCache.put(Integer.valueOf(iHashCode), decimalFormatCreateDecimalFormat);
        }
        BigDecimal bigDecimalFixNegativeZeroAmount = fixNegativeZeroAmount(bigDecimal, z14);
        if (!str.equals("MXN")) {
            if (str2 == null || !str2.equals("kr")) {
                return (str.equals("EUR") && Locale.getDefault().equals(Locale.ITALY)) ? formatAmountForItaly(decimalFormatCreateDecimalFormat, bigDecimal) : shouldHandleNegativePriceForNOPoSAndLocale(bigDecimal, str) ? insertSpaceAtGivenIndexFromStart(3, decimalFormatCreateDecimalFormat.format(bigDecimalFixNegativeZeroAmount)) : decimalFormatCreateDecimalFormat.format(bigDecimalFixNegativeZeroAmount);
            }
            return decimalFormatCreateDecimalFormat.format(bigDecimalFixNegativeZeroAmount).replace("kr", "") + " kr";
        }
        String strReplace = decimalFormatCreateDecimalFormat.format(bigDecimalFixNegativeZeroAmount).replace("$", "").replace("MXN", "").replace("MX", "");
        if (strReplace.startsWith(FlightsConstants.MINUS_OPERATOR)) {
            return "-MXN$" + strReplace.replace(FlightsConstants.MINUS_OPERATOR, "");
        }
        return "MXN$" + strReplace;
    }

    public static Currency getInstance(String str) {
        try {
            return Currency.getInstance(str);
        } catch (IllegalArgumentException e14) {
            throw e14;
        } catch (Exception unused) {
            return null;
        }
    }

    private static String insertSpaceAtGivenIndexFromStart(int i14, String str) {
        return str.substring(0, i14) + " " + str.substring(i14, str.length());
    }

    private static void setNegativePrefixSuffix(BigDecimal bigDecimal, DecimalFormat decimalFormat, String str) {
        String str2 = decimalFormat.format(bigDecimal.abs());
        if (str2.endsWith(str)) {
            decimalFormat.setNegativePrefix(FlightsConstants.MINUS_OPERATOR);
            decimalFormat.setNegativeSuffix(" " + str);
            return;
        }
        if (str2.startsWith(str + " ")) {
            decimalFormat.setNegativePrefix(FlightsConstants.MINUS_OPERATOR + str + " ");
        } else {
            decimalFormat.setNegativePrefix(FlightsConstants.MINUS_OPERATOR + str);
        }
        decimalFormat.setNegativeSuffix("");
    }

    private static boolean shouldHandleNegativePriceForNOPoSAndLocale(BigDecimal bigDecimal, String str) {
        return str.equals("NOK") && Locale.getDefault().equals(new Locale("nb", "NO")) && bigDecimal.compareTo(BigDecimal.ZERO) < 0;
    }

    public boolean add(Money money) {
        if (!canManipulate(money)) {
            return false;
        }
        if (this.currencyCode == null) {
            this.currencyCode = money.getCurrency();
        }
        this.amount = this.amount.add(money.getAmount());
        return true;
    }

    public int compareTo(Money money) {
        if (equals(money)) {
            return 0;
        }
        if (money == null || money.getAmount() == null) {
            return 1;
        }
        return this.amount.compareTo(money.getAmount());
    }

    public int compareToTheWholeValue(Money money) {
        if (equals(money)) {
            return 0;
        }
        if (money == null || money.getAmount() == null) {
            return 1;
        }
        return this.amount.intValue() - money.getAmount().intValue();
    }

    public Money copy() {
        return new Money(this);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Money)) {
            return false;
        }
        Money money = (Money) obj;
        BigDecimal bigDecimal = this.amount;
        boolean z14 = bigDecimal == null;
        BigDecimal bigDecimal2 = money.amount;
        if (z14 == (bigDecimal2 == null) && (bigDecimal == null || bigDecimal.equals(bigDecimal2))) {
            String str = this.currencyCode;
            boolean z15 = str == null;
            String str2 = money.currencyCode;
            if (z15 == (str2 == null) && (str == null || str.equals(str2))) {
                String str3 = this.formattedWholePrice;
                boolean z16 = str3 == null;
                String str4 = money.formattedWholePrice;
                if (z16 == (str4 == null) && (str3 == null || str3.equals(str4))) {
                    return true;
                }
            }
        }
        return false;
    }

    public BigDecimal getAmount() {
        return this.amount;
    }

    public String getCurrency() {
        return this.currencyCode;
    }

    public String getFormattedMoney() {
        return getFormattedMoney(0);
    }

    public String getFormattedMoneyFromAmountAndCurrencyCode() {
        return getFormattedMoneyFromAmountAndCurrencyCode(this.amount, this.currencyCode, 0);
    }

    public String getFormattedMoneyUsingCurrencySymbol(boolean z14) {
        return formatRateWithCurrencySymbol(this.amount, this.currencyCode, this.currencySymbol, z14);
    }

    public boolean hasCents() {
        return this.amount.remainder(BigDecimal.ONE).compareTo(BigDecimal.ZERO) > 0;
    }

    public boolean hasPreformatedMoney() {
        String str = this.formattedPrice;
        if (str != null && !str.isEmpty()) {
            return true;
        }
        String str2 = this.formattedWholePrice;
        return (str2 == null || str2.isEmpty()) ? false : true;
    }

    public boolean isGreaterThanZero() {
        return (isZero() || isLessThanZero()) ? false : true;
    }

    public boolean isLessThanZero() {
        BigDecimal bigDecimal = this.amount;
        return bigDecimal == null || bigDecimal.signum() == -1;
    }

    public boolean isZero() {
        BigDecimal bigDecimal = this.amount;
        return bigDecimal == null || bigDecimal.compareTo(BigDecimal.ZERO) == 0;
    }

    public boolean negate() {
        if (!canManipulate(this)) {
            return false;
        }
        this.amount = this.amount.negate();
        return true;
    }

    public void setAmount(String str) {
        try {
            this.amount = new BigDecimal(str);
        } catch (Exception unused) {
            this.amount = BigDecimal.ZERO;
        }
    }

    public void setCurrency(String str) {
        this.currencyCode = str;
    }

    public boolean subtract(Money money) {
        if (!canManipulate(money)) {
            return false;
        }
        if (this.currencyCode == null) {
            this.currencyCode = money.getCurrency();
        }
        this.amount = this.amount.subtract(money.getAmount());
        return true;
    }

    public String getFormattedMoney(int i14) {
        String str = this.formattedWholePrice;
        return str != null ? str : formatRate(this.amount, this.currencyCode, i14);
    }

    public String getFormattedMoneyFromAmountAndCurrencyCode(int i14) {
        return getFormattedMoneyFromAmountAndCurrencyCode(this.amount, this.currencyCode, i14);
    }

    public Money(Money money) {
        this.amount = money.getAmount();
        this.currencyCode = money.getCurrency();
        this.currencySymbol = money.currencySymbol;
    }

    public static String getFormattedMoneyFromAmountAndCurrencyCode(BigDecimal bigDecimal, String str) {
        return getFormattedMoneyFromAmountAndCurrencyCode(bigDecimal, str, 0);
    }

    public static Currency getInstance(Locale locale) {
        try {
            return Currency.getInstance(locale);
        } catch (IllegalArgumentException e14) {
            throw e14;
        } catch (Exception unused) {
            return null;
        }
    }

    public void setAmount(double d14) {
        this.amount = new BigDecimal(d14);
    }

    public static String getFormattedMoneyFromAmountAndCurrencyCode(BigDecimal bigDecimal, String str, int i14) {
        if (bigDecimal != null && str != null && !str.isEmpty()) {
            return formatRate(bigDecimal, str, i14);
        }
        throw new IllegalStateException("amount != null && Strings.isNotEmpty(currencyCode) failed!");
    }

    public void setAmount(BigDecimal bigDecimal) {
        this.amount = bigDecimal;
    }

    public boolean add(BigDecimal bigDecimal) {
        if (!canManipulate(this)) {
            return false;
        }
        this.amount = this.amount.add(bigDecimal);
        return true;
    }

    public boolean subtract(BigDecimal bigDecimal) {
        if (!canManipulate(this)) {
            return false;
        }
        this.amount = this.amount.subtract(bigDecimal);
        return true;
    }

    public Money(String str, String str2) {
        setAmount(str);
        this.currencyCode = str2;
    }

    private static void setNegativePrefixSuffix(BigDecimal bigDecimal, DecimalFormat decimalFormat, Currency currency, String str) {
        if (decimalFormat.format(bigDecimal).endsWith(currency.getSymbol())) {
            decimalFormat.setNegativePrefix(str);
            decimalFormat.setNegativeSuffix(" " + currency.getSymbol());
            return;
        }
        decimalFormat.setNegativePrefix(str + currency.getSymbol());
        decimalFormat.setNegativeSuffix("");
    }

    public Money(int i14, String str) {
        setAmount(i14);
        this.currencyCode = str;
    }

    public Money(BigDecimal bigDecimal, String str) {
        setAmount(bigDecimal);
        this.currencyCode = str;
    }

    public Money(BigDecimal bigDecimal, String str, String str2) {
        setAmount(bigDecimal);
        this.currencyCode = str;
        this.currencySymbol = str2;
    }

    public Money(float f14, String str, String str2) {
        setAmount(Float.toString(f14));
        this.currencyCode = str;
        this.currencySymbol = str2;
    }
}
