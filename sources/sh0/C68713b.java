package sh0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41404j;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import wf0.C79365b;

/* compiled from: CPUVitalReader.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000b\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\tB\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lsh0/b;", "Lsh0/o;", "Ljava/io/File;", "statFile", "Lbf0/a;", "internalLogger", "<init>", "(Ljava/io/File;Lbf0/a;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Double;", "Ljava/io/File;", "getStatFile$dd_sdk_android_rum_release", "()Ljava/io/File;", "b", "Lbf0/a;", "getInternalLogger$dd_sdk_android_rum_release", "()Lbf0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: sh0.b */
/* loaded from: classes17.dex */
public final class C68713b implements InterfaceC68726o {

    /* renamed from: d */
    @NotNull
    public static final File f275391d = new File("/proc/self/stat");

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final File statFile;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    public C68713b(@NotNull File statFile, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(statFile, "statFile");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.statFile = statFile;
        this.internalLogger = internalLogger;
    }

    @Override // sh0.InterfaceC68726o
    /* renamed from: a */
    public Double mo214795a() {
        String strM250186m;
        if (!C79365b.m250177d(this.statFile, this.internalLogger) || !C79365b.m250174a(this.statFile, this.internalLogger) || (strM250186m = C79365b.m250186m(this.statFile, null, this.internalLogger, 1, null)) == null) {
            return null;
        }
        List listS0 = StringsKt.m130298S0(strM250186m, new char[]{' '}, false, 0, 6, null);
        if (listS0.size() > 13) {
            return C41404j.m130396m((String) listS0.get(13));
        }
        return null;
    }

    public /* synthetic */ C68713b(File file, InterfaceC6448a interfaceC6448a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? f275391d : file, interfaceC6448a);
    }
}
