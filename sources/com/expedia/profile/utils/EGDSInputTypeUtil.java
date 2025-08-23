package com.expedia.profile.utils;

import com.expedia.bookings.data.sdui.form.TextInputType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sb3.EnumC68191p;

/* compiled from: EGDSInputTypeUtil.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/profile/utils/EGDSInputTypeUtil;", "", "<init>", "()V", "Lcom/expedia/bookings/data/sdui/form/TextInputType;", "inputType", "Lsb3/p;", "provide", "(Lcom/expedia/bookings/data/sdui/form/TextInputType;)Lsb3/p;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class EGDSInputTypeUtil {
    public static final int $stable = 0;

    /* compiled from: EGDSInputTypeUtil.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TextInputType.values().length];
            try {
                iArr[TextInputType.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TextInputType.CLEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TextInputType.PASSWORD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TextInputType.PAYMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TextInputType.PHONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TextInputType.NUMBER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final EnumC68191p provide(@NotNull TextInputType inputType) {
        Intrinsics.checkNotNullParameter(inputType, "inputType");
        switch (WhenMappings.$EnumSwitchMapping$0[inputType.ordinal()]) {
            case 1:
                return EnumC68191p.f272818f;
            case 2:
                return EnumC68191p.f272819g;
            case 3:
                return EnumC68191p.f272820h;
            case 4:
                return EnumC68191p.f272821i;
            case 5:
                return EnumC68191p.f272822j;
            case 6:
                return EnumC68191p.f272823k;
            default:
                return EnumC68191p.f272817e;
        }
    }
}
