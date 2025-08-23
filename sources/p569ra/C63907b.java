package p569ra;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: JsonScope.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lra/b;", "", "<init>", "()V", "", "stackSize", "", "stack", "", "", "pathNames", "pathIndices", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I[I[Ljava/lang/String;[I)Ljava/util/List;", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ra.b */
/* loaded from: classes12.dex */
public final class C63907b {

    /* renamed from: a */
    @NotNull
    public static final C63907b f254824a = new C63907b();

    @NotNull
    /* renamed from: a */
    public final List<Object> m198775a(int stackSize, @NotNull int[] stack, @NotNull String[] pathNames, @NotNull int[] pathIndices) {
        String str;
        Intrinsics.checkNotNullParameter(stack, "stack");
        Intrinsics.checkNotNullParameter(pathNames, "pathNames");
        Intrinsics.checkNotNullParameter(pathIndices, "pathIndices");
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < stackSize; i14++) {
            int i15 = stack[i14];
            if (i15 == 1 || i15 == 2) {
                arrayList.add(Integer.valueOf(pathIndices[i14]));
            } else if ((i15 == 3 || i15 == 4 || i15 == 5) && (str = pathNames[i14]) != null) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }
}
