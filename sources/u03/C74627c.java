package u03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.security.MessageDigest;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* compiled from: PKCE.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \f2\u00020\u0001:\u0001\tB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R#\u0010\u0019\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lu03/c;", "", "Lu03/e;", "randomByteGenerator", "Lu03/a;", "byteEncoder", "<init>", "(Lu03/e;Lu03/a;)V", "Lu03/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lu03/d;", "", "d", "()Ljava/lang/String;", "codeVerifier", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "b", "Lu03/e;", "Lu03/a;", "Ljava/security/MessageDigest;", "kotlin.jvm.PlatformType", "Lkotlin/Lazy;", "e", "()Ljava/security/MessageDigest;", "messageDigest", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: u03.c */
/* loaded from: classes3.dex */
public final class C74627c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C74629e randomByteGenerator;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C74625a byteEncoder;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy messageDigest;

    /* compiled from: PKCE.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ljava/security/MessageDigest;", "kotlin.jvm.PlatformType", "g", "()Ljava/security/MessageDigest;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: u03.c$b */
    public static final class b extends Lambda implements Function0<MessageDigest> {

        /* renamed from: d */
        public static final b f301749d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final MessageDigest invoke() {
            return MessageDigest.getInstance("SHA-256");
        }
    }

    public C74627c(@NotNull C74629e randomByteGenerator, @NotNull C74625a byteEncoder) {
        Intrinsics.checkNotNullParameter(randomByteGenerator, "randomByteGenerator");
        Intrinsics.checkNotNullParameter(byteEncoder, "byteEncoder");
        this.randomByteGenerator = randomByteGenerator;
        this.byteEncoder = byteEncoder;
        this.messageDigest = LazyKt__LazyJVMKt.m122956b(b.f301749d);
    }

    @NotNull
    /* renamed from: a */
    public final PKCEParams m234735a() {
        String strM234738d = m234738d();
        return new PKCEParams(strM234738d, m234737c(strM234738d), "S256");
    }

    /* renamed from: b */
    public final String m234736b() {
        return this.byteEncoder.m234733a(this.randomByteGenerator.m234744a(32));
    }

    /* renamed from: c */
    public final String m234737c(String codeVerifier) {
        MessageDigest messageDigestM234739e = m234739e();
        byte[] bytes = codeVerifier.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigestM234739e.digest(bytes);
        C74625a c74625a = this.byteEncoder;
        Intrinsics.m123812g(bArrDigest);
        return c74625a.m234733a(bArrDigest);
    }

    /* renamed from: d */
    public final String m234738d() {
        return m234736b();
    }

    /* renamed from: e */
    public final MessageDigest m234739e() {
        return (MessageDigest) this.messageDigest.getValue();
    }
}
