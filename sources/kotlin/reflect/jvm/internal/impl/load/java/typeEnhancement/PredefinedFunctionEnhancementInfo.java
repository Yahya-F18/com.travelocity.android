package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: predefinedEnhancementInfo.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class PredefinedFunctionEnhancementInfo {

    /* renamed from: a */
    public final TypeEnhancementInfo f161912a;

    /* renamed from: b */
    @NotNull
    public final List<TypeEnhancementInfo> f161913b;

    /* renamed from: c */
    public final String f161914c;

    /* renamed from: d */
    public final PredefinedFunctionEnhancementInfo f161915d;

    public PredefinedFunctionEnhancementInfo() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a */
    public final String m126206a() {
        return this.f161914c;
    }

    @NotNull
    /* renamed from: b */
    public final List<TypeEnhancementInfo> m126207b() {
        return this.f161913b;
    }

    /* renamed from: c */
    public final TypeEnhancementInfo m126208c() {
        return this.f161912a;
    }

    /* renamed from: d */
    public final PredefinedFunctionEnhancementInfo m126209d() {
        return this.f161915d;
    }

    public PredefinedFunctionEnhancementInfo(TypeEnhancementInfo typeEnhancementInfo, @NotNull List<TypeEnhancementInfo> parametersInfo, String str) {
        Intrinsics.checkNotNullParameter(parametersInfo, "parametersInfo");
        this.f161912a = typeEnhancementInfo;
        this.f161913b = parametersInfo;
        this.f161914c = str;
        PredefinedFunctionEnhancementInfo predefinedFunctionEnhancementInfo = null;
        if (str != null) {
            TypeEnhancementInfo typeEnhancementInfoM126242a = typeEnhancementInfo != null ? typeEnhancementInfo.m126242a() : null;
            List<TypeEnhancementInfo> list = parametersInfo;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (TypeEnhancementInfo typeEnhancementInfo2 : list) {
                arrayList.add(typeEnhancementInfo2 != null ? typeEnhancementInfo2.m126242a() : null);
            }
            predefinedFunctionEnhancementInfo = new PredefinedFunctionEnhancementInfo(typeEnhancementInfoM126242a, arrayList, null);
        }
        this.f161915d = predefinedFunctionEnhancementInfo;
    }

    public /* synthetic */ PredefinedFunctionEnhancementInfo(TypeEnhancementInfo typeEnhancementInfo, List list, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : typeEnhancementInfo, (i14 & 2) != 0 ? C41063f.m123527n() : list, (i14 & 4) != 0 ? null : str);
    }
}
