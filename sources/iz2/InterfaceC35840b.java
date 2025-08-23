package iz2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LinkAction.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Liz2/b;", "", "Liz2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Liz2/d;", "resource", "", "getTarget", "()Ljava/lang/String;", "target", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iz2.b */
/* loaded from: classes2.dex */
public interface InterfaceC35840b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f137192a;

    /* compiled from: LinkAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Liz2/b$a;", "", "<init>", "()V", "Liz2/d;", "resource", "", "target", "Liz2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Liz2/d;Ljava/lang/String;)Liz2/b;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iz2.b$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f137192a = new Companion();

        /* compiled from: LinkAction.kt */
        @Metadata(m122959d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"iz2/b$a$a", "Liz2/b;", "Liz2/d;", "b", "Liz2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Liz2/d;", "resource", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getTarget", "()Ljava/lang/String;", "target", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: iz2.b$a$a, reason: collision with other inner class name */
        public static final class C89821a implements InterfaceC35840b {

            /* renamed from: b, reason: from kotlin metadata */
            public final AbstractC35842d resource;

            /* renamed from: c, reason: from kotlin metadata */
            public final String target;

            public C89821a(AbstractC35842d abstractC35842d, String str) {
                this.resource = abstractC35842d;
                this.target = str;
            }

            @Override // iz2.InterfaceC35840b
            /* renamed from: a, reason: from getter */
            public AbstractC35842d getResource() {
                return this.resource;
            }

            @Override // iz2.InterfaceC35840b
            public String getTarget() {
                return this.target;
            }
        }

        /* renamed from: b */
        public static /* synthetic */ InterfaceC35840b m107155b(Companion companion, AbstractC35842d abstractC35842d, String str, int i14, Object obj) {
            if ((i14 & 2) != 0) {
                str = "";
            }
            return companion.m107156a(abstractC35842d, str);
        }

        @JvmOverloads
        @NotNull
        /* renamed from: a */
        public final InterfaceC35840b m107156a(@NotNull AbstractC35842d resource, @NotNull String target) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(target, "target");
            return new C89821a(resource, target);
        }
    }

    @NotNull
    /* renamed from: a */
    AbstractC35842d getResource();

    @NotNull
    String getTarget();
}
