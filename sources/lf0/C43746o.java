package lf0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gg0.C29930h;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sha256HashGenerator.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Llf0/o;", "Llf0/j;", "<init>", "()V", "", "input", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: lf0.o */
/* loaded from: classes17.dex */
public final class C43746o implements InterfaceC43741j {

    /* compiled from: Sha256HashGenerator.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(B)Ljava/lang/CharSequence;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: lf0.o$b */
    public static final class b extends Lambda implements Function1<Byte, CharSequence> {

        /* renamed from: d */
        public static final b f175251d = new b();

        public b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final CharSequence m137451a(byte b14) {
            String str = String.format(Locale.US, "%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b14)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ CharSequence invoke(Byte b14) {
            return m137451a(b14.byteValue());
        }
    }

    /* compiled from: Sha256HashGenerator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.o$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f175252d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Cannot generate SHA-256 hash.";
        }
    }

    @Override // lf0.InterfaceC43741j
    /* renamed from: a */
    public String mo137426a(@NotNull String input) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(input, "input");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = input.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            messageDigest.update(bytes);
            byte[] hashBytes = messageDigest.digest();
            Intrinsics.checkNotNullExpressionValue(hashBytes, "hashBytes");
            return ArraysKt___ArraysKt.m123283u0(hashBytes, "", null, null, 0, null, b.f175251d, 30, null);
        } catch (NoSuchAlgorithmException e14) {
            InterfaceC6448a.b.m28025a(C29930h.m89303a(), InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, c.f175252d, e14, false, null, 48, null);
            return null;
        }
    }
}
