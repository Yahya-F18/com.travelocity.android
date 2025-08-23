package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import com.expediagroup.egds.tokens.AbstractC18527l;
import kotlin.EnumC72525i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FontProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/FontProviderImpl;", "Lcom/expedia/bookings/androidcommon/utils/FontProvider;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Ltf3/i;", "style", "Lcom/expediagroup/egds/tokens/l;", "getFont", "(Ltf3/i;)Lcom/expediagroup/egds/tokens/l;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class FontProviderImpl implements FontProvider {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    /* compiled from: FontProviderImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC72525i.values().length];
            try {
                iArr[EnumC72525i.f292902e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC72525i.f292906i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC72525i.f292907j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC72525i.f292903f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public FontProviderImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.expedia.bookings.androidcommon.utils.FontProvider
    @NotNull
    public AbstractC18527l getFont(@NotNull EnumC72525i style) {
        Intrinsics.checkNotNullParameter(style, "style");
        int i14 = WhenMappings.$EnumSwitchMapping$0[style.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? new AbstractC18527l.d(this.context) : new AbstractC18527l.a(this.context) : new AbstractC18527l.c(this.context) : new AbstractC18527l.b(this.context) : new AbstractC18527l.d(this.context);
    }
}
