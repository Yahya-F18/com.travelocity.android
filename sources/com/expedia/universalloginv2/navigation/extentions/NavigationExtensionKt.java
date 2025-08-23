package com.expedia.universalloginv2.navigation.extentions;

import com.expedia.universalloginv2.navigation.extentions.NavigationExtensionKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC33731g0;
import kotlin.C33728f;
import kotlin.C33730g;
import kotlin.C33742m;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigationExtension.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001aG\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u000522\u0010\u0004\u001a\u001a\u0012\u0016\b\u0001\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00010\u0000\"\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "Lkotlin/Pair;", "", "Li7/g0;", "args", "", "Li7/f;", "navArgs", "([Lkotlin/Pair;)Ljava/util/List;", "universalloginv2_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class NavigationExtensionKt {
    @NotNull
    public static final List<C33728f> navArgs(@NotNull Pair<String, ? extends AbstractC33731g0<?>>... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        ArrayList arrayList = new ArrayList(args.length);
        for (Pair<String, ? extends AbstractC33731g0<?>> pair : args) {
            String strM122967a = pair.m122967a();
            final AbstractC33731g0<?> abstractC33731g0M122968b = pair.m122968b();
            arrayList.add(C33730g.m100094a(strM122967a, new Function1() { // from class: g93.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NavigationExtensionKt.navArgs$lambda$1$lambda$0(abstractC33731g0M122968b, (C33742m) obj);
                }
            }));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navArgs$lambda$1$lambda$0(AbstractC33731g0 abstractC33731g0, C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(abstractC33731g0);
        return Unit.f159932a;
    }
}
