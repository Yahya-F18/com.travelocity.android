package wg0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fs3.InterfaceC27988c;
import java.math.BigInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import zi0.C87435e;

/* compiled from: SpanContextExt.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lfs3/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lfs3/c;)Ljava/lang/String;", "dd-sdk-android-okhttp_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: wg0.b */
/* loaded from: classes17.dex */
public final class C79443b {
    @NotNull
    /* renamed from: a */
    public static final String m250558a(@NotNull InterfaceC27988c interfaceC27988c) {
        BigInteger bigIntegerM274684r;
        String string;
        String strX0;
        Intrinsics.checkNotNullParameter(interfaceC27988c, "<this>");
        C87435e c87435e = interfaceC27988c instanceof C87435e ? (C87435e) interfaceC27988c : null;
        return (c87435e == null || (bigIntegerM274684r = c87435e.m274684r()) == null || (string = bigIntegerM274684r.toString(16)) == null || (strX0 = StringsKt.m130359x0(string, 32, '0')) == null) ? "" : strX0;
    }
}
