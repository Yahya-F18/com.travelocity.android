package zt1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41407m;
import kt1.C41792c;
import org.jetbrains.annotations.NotNull;
import p166d2.InterfaceC21142b1;
import p166d2.InterfaceC21154h0;
import p166d2.TransformedText;
import p724x1.C81400d;

/* compiled from: InputVisualTransformation.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0010\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lzt1/a;", "Ld2/b1;", "<init>", "()V", "", "original", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Ljava/lang/String;", "Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "Ld2/z0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/d;)Ld2/z0;", "Ld2/h0;", "e", "()Ld2/h0;", "mask", "", "offset", "b", "(Ljava/lang/String;I)I", "g", "(I)I", "d", "()I", "maxLengthConstraint", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zt1.a */
/* loaded from: classes18.dex */
public abstract class AbstractC88545a implements InterfaceC21142b1 {

    /* compiled from: InputVisualTransformation.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, m122960d2 = {"zt1/a$a", "Ld2/h0;", "", "offset", "b", "(I)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zt1.a$a */
    public static final class a implements InterfaceC21154h0 {
        public a() {
        }

        @Override // p166d2.InterfaceC21154h0
        /* renamed from: a */
        public int mo9797a(int offset) {
            return AbstractC88545a.this.m278430g(offset);
        }

        @Override // p166d2.InterfaceC21154h0
        /* renamed from: b */
        public int mo9798b(int offset) {
            if (offset <= 0) {
                return 0;
            }
            AbstractC88545a abstractC88545a = AbstractC88545a.this;
            return abstractC88545a.m278425b(abstractC88545a.mo278426c(), offset) + 1;
        }
    }

    @Override // p166d2.InterfaceC21142b1
    @NotNull
    /* renamed from: a */
    public TransformedText mo28191a(@NotNull C81400d text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new TransformedText(new C81400d(mo278429f(text.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String()), null, null, 6, null), mo278428e());
    }

    /* renamed from: b */
    public final int m278425b(@NotNull String mask, int offset) {
        Intrinsics.checkNotNullParameter(mask, "mask");
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < mask.length(); i16++) {
            if (C41792c.m131612d(mask.charAt(i16))) {
                i15++;
            }
            if (i15 < offset) {
                i14++;
            }
        }
        return i14;
    }

    @NotNull
    /* renamed from: c */
    public abstract String mo278426c();

    /* renamed from: d */
    public final int m278427d() {
        String strMo278426c = mo278426c();
        int i14 = 0;
        for (int i15 = 0; i15 < strMo278426c.length(); i15++) {
            if (C41792c.m131612d(strMo278426c.charAt(i15))) {
                i14++;
            }
        }
        return i14;
    }

    @NotNull
    /* renamed from: e */
    public InterfaceC21154h0 mo278428e() {
        return new a();
    }

    @NotNull
    /* renamed from: f */
    public abstract String mo278429f(@NotNull String original);

    /* renamed from: g */
    public final int m278430g(int offset) {
        String strM130429H1 = C41407m.m130429H1(mo278426c(), Math.abs(offset));
        int i14 = 0;
        for (int i15 = 0; i15 < strM130429H1.length(); i15++) {
            if (C41792c.m131612d(strM130429H1.charAt(i15))) {
                i14++;
            }
        }
        return i14;
    }
}
