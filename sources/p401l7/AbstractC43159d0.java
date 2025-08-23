package p401l7;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41399e;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43192u;

/* compiled from: PageEvent.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0004\t\n\u000b\f¨\u0006\r"}, m122960d2 = {"Ll7/d0;", "", "T", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ll7/d0$a;", "Ll7/d0$b;", "Ll7/d0$c;", "Ll7/d0$d;", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l7.d0 */
/* loaded from: classes12.dex */
public abstract class AbstractC43159d0<T> {

    /* compiled from: PageEvent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0010R\u0011\u0010\u001d\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0010¨\u0006\u001e"}, m122960d2 = {"Ll7/d0$a;", "", "T", "Ll7/d0;", "Ll7/w;", "loadType", "", "minPageOffset", "maxPageOffset", "placeholdersRemaining", "<init>", "(Ll7/w;III)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll7/w;", "()Ll7/w;", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "pageCount", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l7.d0$a */
    public static final /* data */ class a<T> extends AbstractC43159d0<T> {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final EnumC43196w loadType;

        /* renamed from: b, reason: from kotlin metadata */
        public final int minPageOffset;

        /* renamed from: c, reason: from kotlin metadata */
        public final int maxPageOffset;

        /* renamed from: d, reason: from kotlin metadata */
        public final int placeholdersRemaining;

        /* compiled from: PageEvent.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: l7.d0$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C89908a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f172202a;

            static {
                int[] iArr = new int[EnumC43196w.values().length];
                try {
                    iArr[EnumC43196w.APPEND.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC43196w.PREPEND.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f172202a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull EnumC43196w loadType, int i14, int i15, int i16) {
            super(null);
            Intrinsics.checkNotNullParameter(loadType, "loadType");
            this.loadType = loadType;
            this.minPageOffset = i14;
            this.maxPageOffset = i15;
            this.placeholdersRemaining = i16;
            if (loadType == EnumC43196w.REFRESH) {
                throw new IllegalArgumentException("Drop load type must be PREPEND or APPEND");
            }
            if (m136089d() <= 0) {
                throw new IllegalArgumentException(("Drop count must be > 0, but was " + m136089d()).toString());
            }
            if (i16 >= 0) {
                return;
            }
            throw new IllegalArgumentException(("Invalid placeholdersRemaining " + i16).toString());
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EnumC43196w getLoadType() {
            return this.loadType;
        }

        /* renamed from: b, reason: from getter */
        public final int getMaxPageOffset() {
            return this.maxPageOffset;
        }

        /* renamed from: c, reason: from getter */
        public final int getMinPageOffset() {
            return this.minPageOffset;
        }

        /* renamed from: d */
        public final int m136089d() {
            return (this.maxPageOffset - this.minPageOffset) + 1;
        }

        /* renamed from: e, reason: from getter */
        public final int getPlaceholdersRemaining() {
            return this.placeholdersRemaining;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return this.loadType == aVar.loadType && this.minPageOffset == aVar.minPageOffset && this.maxPageOffset == aVar.maxPageOffset && this.placeholdersRemaining == aVar.placeholdersRemaining;
        }

        public int hashCode() {
            return (((((this.loadType.hashCode() * 31) + Integer.hashCode(this.minPageOffset)) * 31) + Integer.hashCode(this.maxPageOffset)) * 31) + Integer.hashCode(this.placeholdersRemaining);
        }

        @NotNull
        public String toString() {
            String str;
            int i14 = C89908a.f172202a[this.loadType.ordinal()];
            if (i14 == 1) {
                str = "end";
            } else {
                if (i14 != 2) {
                    throw new IllegalArgumentException("Drop load type must be PREPEND or APPEND");
                }
                str = "front";
            }
            return C41399e.m130389h("PageEvent.Drop from the " + str + " (\n                    |   minPageOffset: " + this.minPageOffset + "\n                    |   maxPageOffset: " + this.maxPageOffset + "\n                    |   placeholdersRemaining: " + this.placeholdersRemaining + "\n                    |)", null, 1, null);
        }
    }

    /* compiled from: PageEvent.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u0000 &*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003:\u0001\u001cBI\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J`\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR#\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010$\u001a\u0004\b&\u0010\u0017R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b!\u0010(\u001a\u0004\b'\u0010*¨\u0006+"}, m122960d2 = {"Ll7/d0$b;", "", "T", "Ll7/d0;", "Ll7/w;", "loadType", "", "Ll7/x0;", "pages", "", "placeholdersBefore", "placeholdersAfter", "Ll7/v;", "sourceLoadStates", "mediatorLoadStates", "<init>", "(Ll7/w;Ljava/util/List;IILl7/v;Ll7/v;)V", "", "toString", "()Ljava/lang/String;", "b", "(Ll7/w;Ljava/util/List;IILl7/v;Ll7/v;)Ll7/d0$b;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll7/w;", "d", "()Ll7/w;", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "h", "g", "e", "Ll7/v;", "i", "()Ll7/v;", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l7.d0$b */
    public static final /* data */ class b<T> extends AbstractC43159d0<T> {

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;

        /* renamed from: h */
        @NotNull
        public static final b<Object> f172204h;

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final EnumC43196w loadType;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final List<TransformablePage<T>> pages;

        /* renamed from: c, reason: from kotlin metadata */
        public final int placeholdersBefore;

        /* renamed from: d, reason: from kotlin metadata */
        public final int placeholdersAfter;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final LoadStates sourceLoadStates;

        /* renamed from: f, reason: from kotlin metadata */
        public final LoadStates mediatorLoadStates;

        /* compiled from: PageEvent.kt */
        @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JU\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u000e\"\b\b\u0002\u0010\u0004*\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010JM\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u000e\"\b\b\u0002\u0010\u0004*\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u0012JM\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00020\u000e\"\b\b\u0002\u0010\u0004*\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00060\u00052\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0013\u0010\u0012R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ll7/d0$b$a;", "", "<init>", "()V", "T", "", "Ll7/x0;", "pages", "", "placeholdersBefore", "placeholdersAfter", "Ll7/v;", "sourceLoadStates", "mediatorLoadStates", "Ll7/d0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;IILl7/v;Ll7/v;)Ll7/d0$b;", "b", "(Ljava/util/List;ILl7/v;Ll7/v;)Ll7/d0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "EMPTY_REFRESH_LOCAL", "Ll7/d0$b;", "e", "()Ll7/d0$b;", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: l7.d0$b$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: d */
            public static /* synthetic */ b m136100d(Companion companion, List list, int i14, int i15, LoadStates loadStates, LoadStates loadStates2, int i16, Object obj) {
                if ((i16 & 16) != 0) {
                    loadStates2 = null;
                }
                return companion.m136103c(list, i14, i15, loadStates, loadStates2);
            }

            @NotNull
            /* renamed from: a */
            public final <T> b<T> m136101a(@NotNull List<TransformablePage<T>> pages, int placeholdersAfter, @NotNull LoadStates sourceLoadStates, LoadStates mediatorLoadStates) {
                Intrinsics.checkNotNullParameter(pages, "pages");
                Intrinsics.checkNotNullParameter(sourceLoadStates, "sourceLoadStates");
                return new b<>(EnumC43196w.APPEND, pages, -1, placeholdersAfter, sourceLoadStates, mediatorLoadStates, null);
            }

            @NotNull
            /* renamed from: b */
            public final <T> b<T> m136102b(@NotNull List<TransformablePage<T>> pages, int placeholdersBefore, @NotNull LoadStates sourceLoadStates, LoadStates mediatorLoadStates) {
                Intrinsics.checkNotNullParameter(pages, "pages");
                Intrinsics.checkNotNullParameter(sourceLoadStates, "sourceLoadStates");
                return new b<>(EnumC43196w.PREPEND, pages, placeholdersBefore, -1, sourceLoadStates, mediatorLoadStates, null);
            }

            @NotNull
            /* renamed from: c */
            public final <T> b<T> m136103c(@NotNull List<TransformablePage<T>> pages, int placeholdersBefore, int placeholdersAfter, @NotNull LoadStates sourceLoadStates, LoadStates mediatorLoadStates) {
                Intrinsics.checkNotNullParameter(pages, "pages");
                Intrinsics.checkNotNullParameter(sourceLoadStates, "sourceLoadStates");
                return new b<>(EnumC43196w.REFRESH, pages, placeholdersBefore, placeholdersAfter, sourceLoadStates, mediatorLoadStates, null);
            }

            @NotNull
            /* renamed from: e */
            public final b<Object> m136104e() {
                return b.f172204h;
            }

            public Companion() {
            }
        }

        static {
            Companion companion = new Companion(null);
            INSTANCE = companion;
            List listM123518e = C41062e.m123518e(TransformablePage.INSTANCE.m136365a());
            AbstractC43192u.NotLoading.Companion companion2 = AbstractC43192u.NotLoading.INSTANCE;
            f172204h = Companion.m136100d(companion, listM123518e, 0, 0, new LoadStates(companion2.m136337b(), companion2.m136336a(), companion2.m136336a()), null, 16, null);
        }

        public /* synthetic */ b(EnumC43196w enumC43196w, List list, int i14, int i15, LoadStates loadStates, LoadStates loadStates2, DefaultConstructorMarker defaultConstructorMarker) {
            this(enumC43196w, list, i14, i15, loadStates, loadStates2);
        }

        /* renamed from: c */
        public static /* synthetic */ b m136092c(b bVar, EnumC43196w enumC43196w, List list, int i14, int i15, LoadStates loadStates, LoadStates loadStates2, int i16, Object obj) {
            if ((i16 & 1) != 0) {
                enumC43196w = bVar.loadType;
            }
            if ((i16 & 2) != 0) {
                list = bVar.pages;
            }
            if ((i16 & 4) != 0) {
                i14 = bVar.placeholdersBefore;
            }
            if ((i16 & 8) != 0) {
                i15 = bVar.placeholdersAfter;
            }
            if ((i16 & 16) != 0) {
                loadStates = bVar.sourceLoadStates;
            }
            if ((i16 & 32) != 0) {
                loadStates2 = bVar.mediatorLoadStates;
            }
            LoadStates loadStates3 = loadStates;
            LoadStates loadStates4 = loadStates2;
            return bVar.m136093b(enumC43196w, list, i14, i15, loadStates3, loadStates4);
        }

        @NotNull
        /* renamed from: b */
        public final b<T> m136093b(@NotNull EnumC43196w loadType, @NotNull List<TransformablePage<T>> pages, int placeholdersBefore, int placeholdersAfter, @NotNull LoadStates sourceLoadStates, LoadStates mediatorLoadStates) {
            Intrinsics.checkNotNullParameter(loadType, "loadType");
            Intrinsics.checkNotNullParameter(pages, "pages");
            Intrinsics.checkNotNullParameter(sourceLoadStates, "sourceLoadStates");
            return new b<>(loadType, pages, placeholdersBefore, placeholdersAfter, sourceLoadStates, mediatorLoadStates);
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final EnumC43196w getLoadType() {
            return this.loadType;
        }

        /* renamed from: e, reason: from getter */
        public final LoadStates getMediatorLoadStates() {
            return this.mediatorLoadStates;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return this.loadType == bVar.loadType && Intrinsics.m123810e(this.pages, bVar.pages) && this.placeholdersBefore == bVar.placeholdersBefore && this.placeholdersAfter == bVar.placeholdersAfter && Intrinsics.m123810e(this.sourceLoadStates, bVar.sourceLoadStates) && Intrinsics.m123810e(this.mediatorLoadStates, bVar.mediatorLoadStates);
        }

        @NotNull
        /* renamed from: f */
        public final List<TransformablePage<T>> m136096f() {
            return this.pages;
        }

        /* renamed from: g, reason: from getter */
        public final int getPlaceholdersAfter() {
            return this.placeholdersAfter;
        }

        /* renamed from: h, reason: from getter */
        public final int getPlaceholdersBefore() {
            return this.placeholdersBefore;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.loadType.hashCode() * 31) + this.pages.hashCode()) * 31) + Integer.hashCode(this.placeholdersBefore)) * 31) + Integer.hashCode(this.placeholdersAfter)) * 31) + this.sourceLoadStates.hashCode()) * 31;
            LoadStates loadStates = this.mediatorLoadStates;
            return iHashCode + (loadStates == null ? 0 : loadStates.hashCode());
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final LoadStates getSourceLoadStates() {
            return this.sourceLoadStates;
        }

        @NotNull
        public String toString() {
            List<T> listM136362b;
            List<T> listM136362b2;
            Iterator<T> it = this.pages.iterator();
            int size = 0;
            while (it.hasNext()) {
                size += ((TransformablePage) it.next()).m136362b().size();
            }
            int i14 = this.placeholdersBefore;
            String strValueOf = DevicePublicKeyStringDef.NONE;
            String strValueOf2 = i14 != -1 ? String.valueOf(i14) : DevicePublicKeyStringDef.NONE;
            int i15 = this.placeholdersAfter;
            if (i15 != -1) {
                strValueOf = String.valueOf(i15);
            }
            LoadStates loadStates = this.mediatorLoadStates;
            StringBuilder sb4 = new StringBuilder();
            sb4.append("PageEvent.Insert for ");
            sb4.append(this.loadType);
            sb4.append(", with ");
            sb4.append(size);
            sb4.append(" items (\n                    |   first item: ");
            TransformablePage c43199x0 = (TransformablePage) CollectionsKt.firstOrNull(this.pages);
            sb4.append((c43199x0 == null || (listM136362b2 = c43199x0.m136362b()) == null) ? null : CollectionsKt.firstOrNull(listM136362b2));
            sb4.append("\n                    |   last item: ");
            TransformablePage c43199x02 = (TransformablePage) CollectionsKt.m123306I0(this.pages);
            sb4.append((c43199x02 == null || (listM136362b = c43199x02.m136362b()) == null) ? null : CollectionsKt.m123306I0(listM136362b));
            sb4.append("\n                    |   placeholdersBefore: ");
            sb4.append(strValueOf2);
            sb4.append("\n                    |   placeholdersAfter: ");
            sb4.append(strValueOf);
            sb4.append("\n                    |   sourceLoadStates: ");
            sb4.append(this.sourceLoadStates);
            sb4.append("\n                    ");
            String string = sb4.toString();
            if (loadStates != null) {
                string = string + "|   mediatorLoadStates: " + loadStates + '\n';
            }
            return C41399e.m130389h(string + "|)", null, 1, null);
        }

        public b(EnumC43196w enumC43196w, List<TransformablePage<T>> list, int i14, int i15, LoadStates loadStates, LoadStates loadStates2) {
            super(null);
            this.loadType = enumC43196w;
            this.pages = list;
            this.placeholdersBefore = i14;
            this.placeholdersAfter = i15;
            this.sourceLoadStates = loadStates;
            this.mediatorLoadStates = loadStates2;
            if (enumC43196w != EnumC43196w.APPEND && i14 < 0) {
                throw new IllegalArgumentException(("Prepend insert defining placeholdersBefore must be > 0, but was " + i14).toString());
            }
            if (enumC43196w == EnumC43196w.PREPEND || i15 >= 0) {
                if (enumC43196w == EnumC43196w.REFRESH && list.isEmpty()) {
                    throw new IllegalArgumentException("Cannot create a REFRESH Insert event with no TransformablePages as this could permanently stall pagination. Note that this check does not prevent empty LoadResults and is instead usually an indication of an internal error in Paging itself.");
                }
            } else {
                throw new IllegalArgumentException(("Append insert defining placeholdersAfter must be > 0, but was " + i15).toString());
            }
        }
    }

    /* compiled from: PageEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ll7/d0$c;", "", "T", "Ll7/d0;", "Ll7/v;", "source", "mediator", "<init>", "(Ll7/v;Ll7/v;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll7/v;", "b", "()Ll7/v;", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l7.d0$c */
    public static final /* data */ class c<T> extends AbstractC43159d0<T> {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final LoadStates source;

        /* renamed from: b, reason: from kotlin metadata */
        public final LoadStates mediator;

        public /* synthetic */ c(LoadStates loadStates, LoadStates loadStates2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(loadStates, (i14 & 2) != 0 ? null : loadStates2);
        }

        /* renamed from: a, reason: from getter */
        public final LoadStates getMediator() {
            return this.mediator;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final LoadStates getSource() {
            return this.source;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof c)) {
                return false;
            }
            c cVar = (c) other;
            return Intrinsics.m123810e(this.source, cVar.source) && Intrinsics.m123810e(this.mediator, cVar.mediator);
        }

        public int hashCode() {
            int iHashCode = this.source.hashCode() * 31;
            LoadStates loadStates = this.mediator;
            return iHashCode + (loadStates == null ? 0 : loadStates.hashCode());
        }

        @NotNull
        public String toString() {
            LoadStates loadStates = this.mediator;
            String str = "PageEvent.LoadStateUpdate (\n                    |   sourceLoadStates: " + this.source + "\n                    ";
            if (loadStates != null) {
                str = str + "|   mediatorLoadStates: " + loadStates + '\n';
            }
            return C41399e.m130389h(str + "|)", null, 1, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull LoadStates source, LoadStates loadStates) {
            super(null);
            Intrinsics.checkNotNullParameter(source, "source");
            this.source = source;
            this.mediator = loadStates;
        }
    }

    /* compiled from: PageEvent.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B-\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u0018\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ll7/d0$d;", "", "T", "Ll7/d0;", "", "data", "Ll7/v;", "sourceLoadStates", "mediatorLoadStates", "<init>", "(Ljava/util/List;Ll7/v;Ll7/v;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ll7/v;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ll7/v;", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l7.d0$d */
    public static final /* data */ class d<T> extends AbstractC43159d0<T> {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final List<T> data;

        /* renamed from: b, reason: from kotlin metadata */
        public final LoadStates sourceLoadStates;

        /* renamed from: c, reason: from kotlin metadata */
        public final LoadStates mediatorLoadStates;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(@NotNull List<? extends T> data, LoadStates loadStates, LoadStates loadStates2) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
            this.sourceLoadStates = loadStates;
            this.mediatorLoadStates = loadStates2;
        }

        @NotNull
        /* renamed from: a */
        public final List<T> m136107a() {
            return this.data;
        }

        /* renamed from: b, reason: from getter */
        public final LoadStates getMediatorLoadStates() {
            return this.mediatorLoadStates;
        }

        /* renamed from: c, reason: from getter */
        public final LoadStates getSourceLoadStates() {
            return this.sourceLoadStates;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof d)) {
                return false;
            }
            d dVar = (d) other;
            return Intrinsics.m123810e(this.data, dVar.data) && Intrinsics.m123810e(this.sourceLoadStates, dVar.sourceLoadStates) && Intrinsics.m123810e(this.mediatorLoadStates, dVar.mediatorLoadStates);
        }

        public int hashCode() {
            int iHashCode = this.data.hashCode() * 31;
            LoadStates loadStates = this.sourceLoadStates;
            int iHashCode2 = (iHashCode + (loadStates == null ? 0 : loadStates.hashCode())) * 31;
            LoadStates loadStates2 = this.mediatorLoadStates;
            return iHashCode2 + (loadStates2 != null ? loadStates2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            LoadStates loadStates = this.mediatorLoadStates;
            String str = "PageEvent.StaticList with " + this.data.size() + " items (\n                    |   first item: " + CollectionsKt.firstOrNull(this.data) + "\n                    |   last item: " + CollectionsKt.m123306I0(this.data) + "\n                    |   sourceLoadStates: " + this.sourceLoadStates + "\n                    ";
            if (loadStates != null) {
                str = str + "|   mediatorLoadStates: " + loadStates + '\n';
            }
            return C41399e.m130389h(str + "|)", null, 1, null);
        }
    }

    public /* synthetic */ AbstractC43159d0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC43159d0() {
    }
}
