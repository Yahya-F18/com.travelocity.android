package qa;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: JsonReader.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001-J\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0000H&¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0000H&¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\u0000H&¢\u0006\u0004\b\n\u0010\u0007J\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000bH&¢\u0006\u0004\b\u0012\u0010\rJ\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H&¢\u0006\u0004\b#\u0010$J\u001d\u0010'\u001a\u00020\u00162\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0%H&¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\"H&¢\u0006\u0004\b)\u0010$J\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020*0%H&¢\u0006\u0004\b+\u0010,ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006.À\u0006\u0001"}, m122960d2 = {"Lqa/f;", "Ljava/io/Closeable;", "Lokio/Closeable;", "Lqa/f$a;", CarouselElement.JSON_PROPERTY_PEEK, "()Lqa/f$a;", "beginArray", "()Lqa/f;", "endArray", "beginObject", "endObject", "", "hasNext", "()Z", "", "nextName", "()Ljava/lang/String;", "nextString", "nextBoolean", "", "nextNull", "()Ljava/lang/Void;", "", "nextInt", "()I", "", "nextDouble", "()D", "", "nextLong", "()J", "Lqa/e;", "nextNumber", "()Lqa/e;", "", "skipValue", "()V", "", "names", "selectName", "(Ljava/util/List;)I", "rewind", "", "getPath", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qa.f */
/* loaded from: classes12.dex */
public interface InterfaceC62144f extends Closeable {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: JsonReader.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lqa/f$a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qa.f$a */
    public static final class a {

        /* renamed from: d */
        public static final a f247131d = new a("BEGIN_ARRAY", 0);

        /* renamed from: e */
        public static final a f247132e = new a("END_ARRAY", 1);

        /* renamed from: f */
        public static final a f247133f = new a("BEGIN_OBJECT", 2);

        /* renamed from: g */
        public static final a f247134g = new a("END_OBJECT", 3);

        /* renamed from: h */
        public static final a f247135h = new a("NAME", 4);

        /* renamed from: i */
        public static final a f247136i = new a("STRING", 5);

        /* renamed from: j */
        public static final a f247137j = new a("NUMBER", 6);

        /* renamed from: k */
        public static final a f247138k = new a("LONG", 7);

        /* renamed from: l */
        public static final a f247139l = new a("BOOLEAN", 8);

        /* renamed from: m */
        public static final a f247140m = new a("NULL", 9);

        /* renamed from: n */
        public static final a f247141n = new a("END_DOCUMENT", 10);

        /* renamed from: o */
        public static final a f247142o = new a("ANY", 11);

        /* renamed from: p */
        public static final /* synthetic */ a[] f247143p;

        /* renamed from: q */
        public static final /* synthetic */ EnumEntries f247144q;

        static {
            a[] aVarArrM193613a = m193613a();
            f247143p = aVarArrM193613a;
            f247144q = EnumEntriesKt.m123683a(aVarArrM193613a);
        }

        public a(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ a[] m193613a() {
            return new a[]{f247131d, f247132e, f247133f, f247134g, f247135h, f247136i, f247137j, f247138k, f247139l, f247140m, f247141n, f247142o};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f247143p.clone();
        }
    }

    @NotNull
    InterfaceC62144f beginArray() throws IOException;

    @NotNull
    InterfaceC62144f beginObject() throws IOException;

    @NotNull
    InterfaceC62144f endArray() throws IOException;

    @NotNull
    InterfaceC62144f endObject() throws IOException;

    @NotNull
    List<Object> getPath();

    boolean hasNext() throws IOException;

    boolean nextBoolean() throws IOException;

    double nextDouble() throws IOException;

    int nextInt() throws IOException;

    long nextLong() throws IOException;

    @NotNull
    String nextName() throws IOException;

    Void nextNull() throws IOException;

    @NotNull
    C62143e nextNumber() throws IOException;

    String nextString() throws IOException;

    @NotNull
    a peek() throws IOException;

    void rewind();

    int selectName(@NotNull List<String> names) throws IOException;

    void skipValue() throws IOException;
}
