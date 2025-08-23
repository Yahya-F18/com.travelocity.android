package p401l7;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43192u;

/* compiled from: MutableLoadStateCollection.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0019\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001c\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\"\u0010\u001f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018¨\u0006 "}, m122960d2 = {"Ll7/b0;", "", "<init>", "()V", "Ll7/v;", "d", "()Ll7/v;", "Ll7/w;", "loadType", "Ll7/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll7/w;)Ll7/u;", "type", "state", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll7/w;Ll7/u;)V", "states", "b", "(Ll7/v;)V", "Ll7/u;", "getRefresh", "()Ll7/u;", "setRefresh", "(Ll7/u;)V", "refresh", "getPrepend", "setPrepend", "prepend", "getAppend", "setAppend", "append", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l7.b0 */
/* loaded from: classes12.dex */
public final class C43155b0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public AbstractC43192u refresh;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public AbstractC43192u prepend;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public AbstractC43192u append;

    /* compiled from: MutableLoadStateCollection.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.b0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f172178a;

        static {
            int[] iArr = new int[EnumC43196w.values().length];
            try {
                iArr[EnumC43196w.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC43196w.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC43196w.PREPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f172178a = iArr;
        }
    }

    public C43155b0() {
        AbstractC43192u.NotLoading.Companion companion = AbstractC43192u.NotLoading.INSTANCE;
        this.refresh = companion.m136337b();
        this.prepend = companion.m136337b();
        this.append = companion.m136337b();
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC43192u m136077a(@NotNull EnumC43196w loadType) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        int i14 = a.f172178a[loadType.ordinal()];
        if (i14 == 1) {
            return this.refresh;
        }
        if (i14 == 2) {
            return this.append;
        }
        if (i14 == 3) {
            return this.prepend;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: b */
    public final void m136078b(@NotNull LoadStates states) {
        Intrinsics.checkNotNullParameter(states, "states");
        this.refresh = states.getRefresh();
        this.append = states.getAppend();
        this.prepend = states.getPrepend();
    }

    /* renamed from: c */
    public final void m136079c(@NotNull EnumC43196w type, @NotNull AbstractC43192u state) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        int i14 = a.f172178a[type.ordinal()];
        if (i14 == 1) {
            this.refresh = state;
        } else if (i14 == 2) {
            this.append = state;
        } else {
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            this.prepend = state;
        }
    }

    @NotNull
    /* renamed from: d */
    public final LoadStates m136080d() {
        return new LoadStates(this.refresh, this.prepend, this.append);
    }
}
