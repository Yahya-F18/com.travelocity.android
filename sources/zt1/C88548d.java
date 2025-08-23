package zt1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.C41407m;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p166d2.InterfaceC21154h0;

/* compiled from: ThousandsSeparatorVisualTransformation.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0010B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lzt1/d;", "Lzt1/a;", "", "mask", "<init>", "(Ljava/lang/String;)V", "original", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Ljava/lang/String;", "Ld2/h0;", "e", "()Ld2/h0;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zt1.d */
/* loaded from: classes18.dex */
public final class C88548d extends AbstractC88545a {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String mask;

    /* compiled from: ThousandsSeparatorVisualTransformation.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, m122960d2 = {"zt1/d$b", "Ld2/h0;", "", "offset", "b", "(I)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zt1.d$b */
    public static final class b implements InterfaceC21154h0 {
        public b() {
        }

        @Override // p166d2.InterfaceC21154h0
        /* renamed from: a */
        public int mo9797a(int offset) {
            return C88548d.this.m278430g(offset);
        }

        @Override // p166d2.InterfaceC21154h0
        /* renamed from: b */
        public int mo9798b(int offset) {
            if (offset <= 0) {
                return 0;
            }
            C88548d c88548d = C88548d.this;
            return C41123b.m123974l(c88548d.m278425b(C41407m.m130427F1(c88548d.getMask()).toString(), offset) + 1, C88548d.this.getMask().length());
        }
    }

    public C88548d(@NotNull String mask) {
        Intrinsics.checkNotNullParameter(mask, "mask");
        this.mask = mask;
    }

    @Override // zt1.AbstractC88545a
    @NotNull
    /* renamed from: c, reason: from getter */
    public String getMask() {
        return this.mask;
    }

    @Override // zt1.AbstractC88545a
    @NotNull
    /* renamed from: e */
    public InterfaceC21154h0 mo278428e() {
        return new b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zt1.AbstractC88545a
    @NotNull
    /* renamed from: f */
    public String mo278429f(@NotNull String original) {
        String strM122974b;
        Intrinsics.checkNotNullParameter(original, "original");
        if (StringsKt.m130339n0(original)) {
            return original;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            strM122974b = Result.m122974b(new DecimalFormat(getMask()).format(Long.parseLong(original)));
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            strM122974b = Result.m122974b(ResultKt.m122983a(th4));
        }
        if (Result.m122977e(strM122974b) == null) {
            original = strM122974b;
        }
        return original;
    }
}
