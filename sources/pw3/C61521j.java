package pw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: SerialDescriptor.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\"$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\"$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\t\u0010\u0005\u001a\u0004\b\b\u0010\u0003¨\u0006\u000b"}, m122960d2 = {"Lpw3/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpw3/f;)Ljava/lang/Iterable;", "getElementDescriptors$annotations", "(Lpw3/f;)V", "elementDescriptors", "", "b", "getElementNames$annotations", "elementNames", "kotlinx-serialization-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pw3.j */
/* loaded from: classes11.dex */
public final class C61521j {

    /* compiled from: SerialDescriptor.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"pw3/j$a", "", "Lpw3/f;", "", "hasNext", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lpw3/f;", "", "d", "I", "elementsLeft", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pw3.j$a */
    public static final class a implements Iterator<InterfaceC61517f>, KMappedMarker {

        /* renamed from: d, reason: from kotlin metadata */
        public int elementsLeft;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC61517f f244608e;

        public a(InterfaceC61517f interfaceC61517f) {
            this.f244608e = interfaceC61517f;
            this.elementsLeft = interfaceC61517f.getElementsCount();
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC61517f next() {
            InterfaceC61517f interfaceC61517f = this.f244608e;
            int elementsCount = interfaceC61517f.getElementsCount();
            int i14 = this.elementsLeft;
            this.elementsLeft = i14 - 1;
            return interfaceC61517f.mo192109d(elementsCount - i14);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.elementsLeft > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* compiled from: SerialDescriptor.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0010(\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"pw3/j$b", "", "", "", "hasNext", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "", "d", "I", "elementsLeft", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pw3.j$b */
    public static final class b implements Iterator<String>, KMappedMarker {

        /* renamed from: d, reason: from kotlin metadata */
        public int elementsLeft;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC61517f f244610e;

        public b(InterfaceC61517f interfaceC61517f) {
            this.f244610e = interfaceC61517f;
            this.elementsLeft = interfaceC61517f.getElementsCount();
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            InterfaceC61517f interfaceC61517f = this.f244610e;
            int elementsCount = interfaceC61517f.getElementsCount();
            int i14 = this.elementsLeft;
            this.elementsLeft = i14 - 1;
            return interfaceC61517f.mo192111f(elementsCount - i14);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.elementsLeft > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* compiled from: Iterables.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, m122960d2 = {"kotlin/collections/CollectionsKt__IterablesKt$Iterable$1", "", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw3.j$c */
    public static final class c implements Iterable<InterfaceC61517f>, KMappedMarker {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC61517f f244611d;

        public c(InterfaceC61517f interfaceC61517f) {
            this.f244611d = interfaceC61517f;
        }

        @Override // java.lang.Iterable
        public Iterator<InterfaceC61517f> iterator() {
            return new a(this.f244611d);
        }
    }

    /* compiled from: Iterables.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, m122960d2 = {"kotlin/collections/CollectionsKt__IterablesKt$Iterable$1", "", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw3.j$d */
    public static final class d implements Iterable<String>, KMappedMarker {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC61517f f244612d;

        public d(InterfaceC61517f interfaceC61517f) {
            this.f244612d = interfaceC61517f;
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return new b(this.f244612d);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Iterable<InterfaceC61517f> m192125a(@NotNull InterfaceC61517f interfaceC61517f) {
        Intrinsics.checkNotNullParameter(interfaceC61517f, "<this>");
        return new c(interfaceC61517f);
    }

    @NotNull
    /* renamed from: b */
    public static final Iterable<String> m192126b(@NotNull InterfaceC61517f interfaceC61517f) {
        Intrinsics.checkNotNullParameter(interfaceC61517f, "<this>");
        return new d(interfaceC61517f);
    }
}
