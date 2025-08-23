package e03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import o03.SessionAction;
import org.jetbrains.annotations.NotNull;

/* compiled from: extensions.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "Lo03/x8$b;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/lang/String;", "universal-login_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: e03.b */
/* loaded from: classes17.dex */
public final class C23806b {

    /* compiled from: extensions.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lo03/x8$b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/x8$b;)Ljava/lang/CharSequence;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: e03.b$a */
    public static final class a extends Lambda implements Function1<SessionAction.Session, CharSequence> {

        /* renamed from: d */
        public static final a f83463d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(@NotNull SessionAction.Session it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return CollectionsKt.m123302E0(C41077t.m123595o(TuplesKt.m122991a("domain", it.getDomain()), TuplesKt.m122991a("name", it.getName()), TuplesKt.m122991a("value", it.getValue())).entrySet(), null, null, null, 0, null, null, 63, null);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final String m69941a(@NotNull List<SessionAction.Session> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return CollectionsKt.m123302E0(list, null, null, null, 0, null, a.f83463d, 31, null);
    }
}
