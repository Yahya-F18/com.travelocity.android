package com.expedia.packages.utils;

import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.AbstractC46506w0;
import md0.DateInput;
import md0.PropertyNaturalKeyInput;
import md0.ax1;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesPropertyNaturalKeyInputUtils.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"Lmd0/t13;", "getDummyKeyInfo", "()Lmd0/t13;", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesPropertyNaturalKeyInputUtilsKt {
    @NotNull
    public static final PropertyNaturalKeyInput getDummyKeyInfo() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(null);
        DateInput dateInput = new DateInput(0, 0, 0);
        DateInput dateInput2 = new DateInput(0, 0, 0);
        ax1 ax1VarValueOf = ax1.valueOf("UNKNOWN__");
        Boolean bool = Boolean.FALSE;
        return new PropertyNaturalKeyInput(abstractC46506w0M146519c, dateInput, dateInput2, null, "", ax1VarValueOf, null, null, null, new AbstractC46506w0.Present(bool), new AbstractC46506w0.Present(bool), "", new AbstractC46506w0.Present(""), C41063f.m123527n(), "", companion.m146519c(null), 456, null);
    }
}
