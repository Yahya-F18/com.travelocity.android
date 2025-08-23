package p040b9;

import androidx.work.AbstractC4957v;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p731x8.C81815u;
import p731x8.C81818x;
import p731x8.InterfaceC81804j;
import p731x8.InterfaceC81809o;
import p731x8.InterfaceC81820z;
import p731x8.SystemIdInfo;

/* compiled from: DiagnosticsWorker.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\u001a5\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a1\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0015\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lx8/o;", "workNameDao", "Lx8/z;", "workTagDao", "Lx8/j;", "systemIdInfoDao", "", "Lx8/u;", "workSpecs", "", "d", "(Lx8/o;Lx8/z;Lx8/j;Ljava/util/List;)Ljava/lang/String;", "workSpec", "name", "", "systemId", C20314k.a.f69535g, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx8/u;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "TAG", "work-runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: b9.e */
/* loaded from: classes12.dex */
public final class C6236e {

    /* renamed from: a */
    @NotNull
    public static final String f32457a;

    static {
        String strM23600i = AbstractC4957v.m23600i("DiagnosticsWrkr");
        Intrinsics.checkNotNullExpressionValue(strM23600i, "tagWithPrefix(\"DiagnosticsWrkr\")");
        f32457a = strM23600i;
    }

    /* renamed from: c */
    public static final String m27469c(C81815u c81815u, String str, Integer num, String str2) {
        return '\n' + c81815u.id + "\t " + c81815u.workerClassName + "\t " + num + "\t " + c81815u.state.name() + "\t " + str + "\t " + str2 + '\t';
    }

    /* renamed from: d */
    public static final String m27470d(InterfaceC81809o interfaceC81809o, InterfaceC81820z interfaceC81820z, InterfaceC81804j interfaceC81804j, List<C81815u> list) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        for (C81815u c81815u : list) {
            SystemIdInfo systemIdInfoMo259113e = interfaceC81804j.mo259113e(C81818x.m259199a(c81815u));
            sb4.append(m27469c(c81815u, CollectionsKt.m123302E0(interfaceC81809o.mo259127a(c81815u.id), ",", null, null, 0, null, null, 62, null), systemIdInfoMo259113e != null ? Integer.valueOf(systemIdInfoMo259113e.systemId) : null, CollectionsKt.m123302E0(interfaceC81820z.mo259082d(c81815u.id), ",", null, null, 0, null, null, 62, null)));
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
