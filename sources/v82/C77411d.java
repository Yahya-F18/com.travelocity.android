package v82;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.security.MessageDigest;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* compiled from: PKCE.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R#\u0010\u001a\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lv82/d;", "", "Lv82/f;", "randomByteGenerator", "Lv82/a;", "byteEncoder", "<init>", "(Lv82/f;Lv82/a;)V", "Lv82/e;", "b", "()Lv82/e;", "", "e", "()Ljava/lang/String;", "codeVerifier", "d", "(Ljava/lang/String;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv82/f;", "Lv82/a;", "Ljava/security/MessageDigest;", "kotlin.jvm.PlatformType", "Lkotlin/Lazy;", PhoneLaunchActivity.TAG, "()Ljava/security/MessageDigest;", "messageDigest", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v82.d */
/* loaded from: classes19.dex */
public final class C77411d {

    /* renamed from: e */
    public static final int f314518e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C77413f randomByteGenerator;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C77408a byteEncoder;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy messageDigest;

    public C77411d(@NotNull C77413f randomByteGenerator, @NotNull C77408a byteEncoder) {
        Intrinsics.checkNotNullParameter(randomByteGenerator, "randomByteGenerator");
        Intrinsics.checkNotNullParameter(byteEncoder, "byteEncoder");
        this.randomByteGenerator = randomByteGenerator;
        this.byteEncoder = byteEncoder;
        this.messageDigest = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: v82.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C77411d.m242856g();
            }
        });
    }

    /* renamed from: g */
    public static final MessageDigest m242856g() {
        return MessageDigest.getInstance("SHA-256");
    }

    @NotNull
    /* renamed from: b */
    public final PKCEParams m242857b() {
        String strM242860e = m242860e();
        return new PKCEParams(strM242860e, m242859d(strM242860e), "S256");
    }

    /* renamed from: c */
    public final String m242858c() {
        return this.byteEncoder.m242853a(this.randomByteGenerator.m242865a(32));
    }

    /* renamed from: d */
    public final String m242859d(String codeVerifier) {
        MessageDigest messageDigestM242861f = m242861f();
        byte[] bytes = codeVerifier.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigestM242861f.digest(bytes);
        C77408a c77408a = this.byteEncoder;
        Intrinsics.m123812g(bArrDigest);
        return c77408a.m242853a(bArrDigest);
    }

    /* renamed from: e */
    public final String m242860e() {
        return m242858c();
    }

    /* renamed from: f */
    public final MessageDigest m242861f() {
        return (MessageDigest) this.messageDigest.getValue();
    }
}
