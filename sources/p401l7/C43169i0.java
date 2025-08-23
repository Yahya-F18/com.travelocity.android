package p401l7;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43153a1;
import p401l7.AbstractC43159d0;
import p401l7.AbstractC43192u;

/* compiled from: PagePresenter.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0010\b\u0000\u0018\u0000 0*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u00027%B+\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bB\u0017\b\u0016\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\n\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0014J#\u0010\u001f\u001a\u00020\u001e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020$2\u0006\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u0007*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004H\u0002¢\u0006\u0004\b)\u0010*J%\u0010,\u001a\u00020\u001e2\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u00072\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J%\u00104\u001a\u00020\u001e2\f\u00103\u001a\b\u0012\u0004\u0012\u00028\u0000022\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b4\u00105R \u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R$\u0010=\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u00078\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b%\u0010:\u001a\u0004\b;\u0010<R$\u0010\b\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u00078\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b'\u0010:\u001a\u0004\b>\u0010<R$\u0010\t\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u00078\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b4\u0010:\u001a\u0004\b?\u0010<R\u0014\u0010A\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010<R\u0014\u0010C\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010<R\u0014\u0010E\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010<¨\u0006F"}, m122960d2 = {"Ll7/i0;", "", "T", "Ll7/c0;", "", "Ll7/x0;", "pages", "", "placeholdersBefore", "placeholdersAfter", "<init>", "(Ljava/util/List;II)V", "Ll7/d0$b;", "insertEvent", "(Ll7/d0$b;)V", "", "toString", "()Ljava/lang/String;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "g", "(I)Ljava/lang/Object;", "Ll7/s;", "r", "()Ll7/s;", "localIndex", "h", "Ll7/d0;", "pageEvent", "Ll7/i0$b;", "callback", "", "q", "(Ll7/d0;Ll7/i0$b;)V", "Ll7/a1$b;", "o", "()Ll7/a1$b;", "Ll7/a1$a;", "b", "(I)Ll7/a1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)V", PhoneLaunchActivity.TAG, "(Ljava/util/List;)I", "insert", "p", "(Ll7/d0$b;Ll7/i0$b;)V", "Lkotlin/ranges/IntRange;", "pageOffsetsToDrop", "e", "(Lkotlin/ranges/IntRange;)I", "Ll7/d0$a;", "drop", "d", "(Ll7/d0$a;Ll7/i0$b;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "<set-?>", "I", "n", "()I", "storageCount", "l", "k", "m", "size", "i", "originalPageOffsetFirst", "j", "originalPageOffsetLast", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l7.i0 */
/* loaded from: classes12.dex */
public final class C43169i0<T> implements InterfaceC43157c0<T> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    @NotNull
    public static final C43169i0<Object> f172450f = new C43169i0<>(AbstractC43159d0.b.INSTANCE.m136104e());

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<TransformablePage<T>> pages;

    /* renamed from: b, reason: from kotlin metadata */
    public int storageCount;

    /* renamed from: c, reason: from kotlin metadata */
    public int placeholdersBefore;

    /* renamed from: d, reason: from kotlin metadata */
    public int placeholdersAfter;

    /* compiled from: PagePresenter.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\b\b\u0001\u0010\u0004*\u00020\u00012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ll7/i0$a;", "", "<init>", "()V", "T", "Ll7/d0$b;", "event", "Ll7/i0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll7/d0$b;)Ll7/i0;", "INITIAL", "Ll7/i0;", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.i0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final <T> C43169i0<T> m136225a(AbstractC43159d0.b<T> event) {
            if (event != null) {
                return new C43169i0<>(event);
            }
            C43169i0<T> c43169i0 = C43169i0.f172450f;
            Intrinsics.m123813h(c43169i0, "null cannot be cast to non-null type androidx.paging.PagePresenter<T of androidx.paging.PagePresenter.Companion.initial>");
            return c43169i0;
        }

        public Companion() {
        }
    }

    /* compiled from: PagePresenter.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0007J\u001f\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0007J'\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0015\u0010\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0017À\u0006\u0001"}, m122960d2 = {"Ll7/i0$b;", "", "", "position", "count", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(II)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Ll7/w;", "loadType", "", "fromMediator", "Ll7/u;", "loadState", "d", "(Ll7/w;ZLl7/u;)V", "Ll7/v;", "source", "mediator", "e", "(Ll7/v;Ll7/v;)V", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.i0$b */
    public interface b {
        /* renamed from: a */
        void mo136226a(int position, int count);

        /* renamed from: b */
        void mo136227b(int position, int count);

        /* renamed from: c */
        void mo136228c(int position, int count);

        /* renamed from: d */
        void mo136229d(@NotNull EnumC43196w loadType, boolean fromMediator, @NotNull AbstractC43192u loadState);

        /* renamed from: e */
        void mo136230e(@NotNull LoadStates source, LoadStates mediator);
    }

    /* compiled from: PagePresenter.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.i0$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f172455a;

        static {
            int[] iArr = new int[EnumC43196w.values().length];
            try {
                iArr[EnumC43196w.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC43196w.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC43196w.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f172455a = iArr;
        }
    }

    public C43169i0(@NotNull List<TransformablePage<T>> pages, int i14, int i15) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        this.pages = CollectionsKt.m123358t1(pages);
        this.storageCount = m136212f(pages);
        this.placeholdersBefore = i14;
        this.placeholdersAfter = i15;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC43153a1.a m136208b(int index) {
        int i14 = 0;
        int placeholdersBefore = index - getPlaceholdersBefore();
        while (placeholdersBefore >= this.pages.get(i14).m136362b().size() && i14 < C41063f.m123529p(this.pages)) {
            placeholdersBefore -= this.pages.get(i14).m136362b().size();
            i14++;
        }
        return this.pages.get(i14).m136364d(placeholdersBefore, index - getPlaceholdersBefore(), ((m136219m() - index) - getPlaceholdersAfter()) - 1, m136215i(), m136216j());
    }

    /* renamed from: c */
    public final void m136209c(int index) {
        if (index < 0 || index >= m136219m()) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + m136219m());
        }
    }

    /* renamed from: d */
    public final void m136210d(AbstractC43159d0.a<T> drop, b callback) {
        int iM136219m = m136219m();
        EnumC43196w loadType = drop.getLoadType();
        EnumC43196w enumC43196w = EnumC43196w.PREPEND;
        if (loadType != enumC43196w) {
            int placeholdersAfter = getPlaceholdersAfter();
            this.storageCount = getStorageCount() - m136211e(new IntRange(drop.getMinPageOffset(), drop.getMaxPageOffset()));
            this.placeholdersAfter = drop.getPlaceholdersRemaining();
            int iM136219m2 = m136219m() - iM136219m;
            if (iM136219m2 > 0) {
                callback.mo136226a(iM136219m, iM136219m2);
            } else if (iM136219m2 < 0) {
                callback.mo136227b(iM136219m + iM136219m2, -iM136219m2);
            }
            int placeholdersRemaining = drop.getPlaceholdersRemaining() - (placeholdersAfter - (iM136219m2 < 0 ? Math.min(placeholdersAfter, -iM136219m2) : 0));
            if (placeholdersRemaining > 0) {
                callback.mo136228c(m136219m() - drop.getPlaceholdersRemaining(), placeholdersRemaining);
            }
            callback.mo136229d(EnumC43196w.APPEND, false, AbstractC43192u.NotLoading.INSTANCE.m136337b());
            return;
        }
        int placeholdersBefore = getPlaceholdersBefore();
        this.storageCount = getStorageCount() - m136211e(new IntRange(drop.getMinPageOffset(), drop.getMaxPageOffset()));
        this.placeholdersBefore = drop.getPlaceholdersRemaining();
        int iM136219m3 = m136219m() - iM136219m;
        if (iM136219m3 > 0) {
            callback.mo136226a(0, iM136219m3);
        } else if (iM136219m3 < 0) {
            callback.mo136227b(0, -iM136219m3);
        }
        int iMax = Math.max(0, placeholdersBefore + iM136219m3);
        int placeholdersRemaining2 = drop.getPlaceholdersRemaining() - iMax;
        if (placeholdersRemaining2 > 0) {
            callback.mo136228c(iMax, placeholdersRemaining2);
        }
        callback.mo136229d(enumC43196w, false, AbstractC43192u.NotLoading.INSTANCE.m136337b());
    }

    /* renamed from: e */
    public final int m136211e(IntRange pageOffsetsToDrop) {
        Iterator<TransformablePage<T>> it = this.pages.iterator();
        int size = 0;
        while (it.hasNext()) {
            TransformablePage<T> next = it.next();
            int[] originalPageOffsets = next.getOriginalPageOffsets();
            int length = originalPageOffsets.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    break;
                }
                if (pageOffsetsToDrop.m123936u(originalPageOffsets[i14])) {
                    size += next.m136362b().size();
                    it.remove();
                    break;
                }
                i14++;
            }
        }
        return size;
    }

    /* renamed from: f */
    public final int m136212f(List<TransformablePage<T>> list) {
        Iterator<T> it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((TransformablePage) it.next()).m136362b().size();
        }
        return size;
    }

    /* renamed from: g */
    public final T m136213g(int index) {
        m136209c(index);
        int placeholdersBefore = index - getPlaceholdersBefore();
        if (placeholdersBefore < 0 || placeholdersBefore >= getStorageCount()) {
            return null;
        }
        return m136214h(placeholdersBefore);
    }

    @NotNull
    /* renamed from: h */
    public T m136214h(int localIndex) {
        int size = this.pages.size();
        int i14 = 0;
        while (i14 < size) {
            int size2 = this.pages.get(i14).m136362b().size();
            if (size2 > localIndex) {
                break;
            }
            localIndex -= size2;
            i14++;
        }
        return this.pages.get(i14).m136362b().get(localIndex);
    }

    /* renamed from: i */
    public final int m136215i() {
        Integer numM123212J0 = ArraysKt___ArraysKt.m123212J0(((TransformablePage) CollectionsKt.m123361v0(this.pages)).getOriginalPageOffsets());
        Intrinsics.m123812g(numM123212J0);
        return numM123212J0.intValue();
    }

    /* renamed from: j */
    public final int m136216j() {
        Integer numM123208H0 = ArraysKt___ArraysKt.m123208H0(((TransformablePage) CollectionsKt.m123304G0(this.pages)).getOriginalPageOffsets());
        Intrinsics.m123812g(numM123208H0);
        return numM123208H0.intValue();
    }

    /* renamed from: k, reason: from getter */
    public int getPlaceholdersAfter() {
        return this.placeholdersAfter;
    }

    /* renamed from: l, reason: from getter */
    public int getPlaceholdersBefore() {
        return this.placeholdersBefore;
    }

    /* renamed from: m */
    public int m136219m() {
        return getPlaceholdersBefore() + getStorageCount() + getPlaceholdersAfter();
    }

    /* renamed from: n, reason: from getter */
    public int getStorageCount() {
        return this.storageCount;
    }

    @NotNull
    /* renamed from: o */
    public final AbstractC43153a1.b m136221o() {
        int storageCount = getStorageCount() / 2;
        return new AbstractC43153a1.b(storageCount, storageCount, m136215i(), m136216j());
    }

    /* renamed from: p */
    public final void m136222p(AbstractC43159d0.b<T> insert, b callback) {
        int iM136212f = m136212f(insert.m136096f());
        int iM136219m = m136219m();
        int i14 = c.f172455a[insert.getLoadType().ordinal()];
        if (i14 == 1) {
            throw new IllegalStateException("Paging received a refresh event in the middle of an actively loading generation\nof PagingData. If you see this exception, it is most likely a bug in the library.\nPlease file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106");
        }
        if (i14 == 2) {
            int iMin = Math.min(getPlaceholdersBefore(), iM136212f);
            int placeholdersBefore = getPlaceholdersBefore() - iMin;
            int i15 = iM136212f - iMin;
            this.pages.addAll(0, insert.m136096f());
            this.storageCount = getStorageCount() + iM136212f;
            this.placeholdersBefore = insert.getPlaceholdersBefore();
            callback.mo136228c(placeholdersBefore, iMin);
            callback.mo136226a(0, i15);
            int iM136219m2 = (m136219m() - iM136219m) - i15;
            if (iM136219m2 > 0) {
                callback.mo136226a(0, iM136219m2);
            } else if (iM136219m2 < 0) {
                callback.mo136227b(0, -iM136219m2);
            }
        } else if (i14 == 3) {
            int iMin2 = Math.min(getPlaceholdersAfter(), iM136212f);
            int placeholdersBefore2 = getPlaceholdersBefore() + getStorageCount();
            int i16 = iM136212f - iMin2;
            List<TransformablePage<T>> list = this.pages;
            list.addAll(list.size(), insert.m136096f());
            this.storageCount = getStorageCount() + iM136212f;
            this.placeholdersAfter = insert.getPlaceholdersAfter();
            callback.mo136228c(placeholdersBefore2, iMin2);
            callback.mo136226a(placeholdersBefore2 + iMin2, i16);
            int iM136219m3 = (m136219m() - iM136219m) - i16;
            if (iM136219m3 > 0) {
                callback.mo136226a(m136219m() - iM136219m3, iM136219m3);
            } else if (iM136219m3 < 0) {
                callback.mo136227b(m136219m(), -iM136219m3);
            }
        }
        callback.mo136230e(insert.getSourceLoadStates(), insert.getMediatorLoadStates());
    }

    /* renamed from: q */
    public final void m136223q(@NotNull AbstractC43159d0<T> pageEvent, @NotNull b callback) {
        Intrinsics.checkNotNullParameter(pageEvent, "pageEvent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (pageEvent instanceof AbstractC43159d0.b) {
            m136222p((AbstractC43159d0.b) pageEvent, callback);
            return;
        }
        if (pageEvent instanceof AbstractC43159d0.a) {
            m136210d((AbstractC43159d0.a) pageEvent, callback);
        } else if (pageEvent instanceof AbstractC43159d0.c) {
            AbstractC43159d0.c cVar = (AbstractC43159d0.c) pageEvent;
            callback.mo136230e(cVar.getSource(), cVar.getMediator());
        } else if (pageEvent instanceof AbstractC43159d0.d) {
            throw new IllegalStateException("Paging received an event to display a static list, while still actively loading\nfrom an existing generation of PagingData. If you see this exception, it is most\nlikely a bug in the library. Please file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106");
        }
    }

    @NotNull
    /* renamed from: r */
    public final C43188s<T> m136224r() {
        int placeholdersBefore = getPlaceholdersBefore();
        int placeholdersAfter = getPlaceholdersAfter();
        List<TransformablePage<T>> list = this.pages;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, ((TransformablePage) it.next()).m136362b());
        }
        return new C43188s<>(placeholdersBefore, placeholdersAfter, arrayList);
    }

    @NotNull
    public String toString() {
        int storageCount = getStorageCount();
        ArrayList arrayList = new ArrayList(storageCount);
        for (int i14 = 0; i14 < storageCount; i14++) {
            arrayList.add(m136214h(i14));
        }
        return "[(" + getPlaceholdersBefore() + " placeholders), " + CollectionsKt.m123302E0(arrayList, null, null, null, 0, null, null, 63, null) + ", (" + getPlaceholdersAfter() + " placeholders)]";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C43169i0(@NotNull AbstractC43159d0.b<T> insertEvent) {
        this(insertEvent.m136096f(), insertEvent.getPlaceholdersBefore(), insertEvent.getPlaceholdersAfter());
        Intrinsics.checkNotNullParameter(insertEvent, "insertEvent");
    }
}
