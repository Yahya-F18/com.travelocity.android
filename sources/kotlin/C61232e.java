package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: AddOrChangeProfilePicUtils.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Ljava/io/File;", "file", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/File;)Ljava/lang/String;", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw1.e */
/* loaded from: classes18.dex */
public final class C61232e {
    @NotNull
    /* renamed from: a */
    public static final String m191215a(@NotNull File file) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(file, "file");
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i14 = fileInputStream.read(bArr);
                if (i14 == -1) {
                    Unit unit = Unit.f159932a;
                    CloseableKt.m123703a(fileInputStream, null);
                    String strEncodeToString = Base64.getEncoder().encodeToString(messageDigest.digest());
                    Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
                    return strEncodeToString;
                }
                messageDigest.update(bArr, 0, i14);
            }
        } finally {
        }
    }
}
