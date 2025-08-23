package p319ih;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealsContentContainerGroup.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0018\u0019\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\t¨\u0006\u001a"}, m122960d2 = {"Lih/r;", "Lma/m0;", "Lih/r$b;", "content", "", "contentId", "<init>", "(Lih/r$b;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lih/r$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lih/r$b;", "e", "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ih.r, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class DealsContentContainerGroup implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Content content;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String contentId;

    /* compiled from: DealsContentContainerGroup.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lih/r$a;", "", "", "__typename", "Lih/m;", "dealsBodySection", "<init>", "(Ljava/lang/String;Lih/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lih/m;", "()Lih/m;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ih.r$a, reason: from toString */
    public static final /* data */ class Body {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DealsBodySection dealsBodySection;

        public Body(@NotNull String __typename, @NotNull DealsBodySection dealsBodySection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dealsBodySection, "dealsBodySection");
            this.__typename = __typename;
            this.dealsBodySection = dealsBodySection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DealsBodySection getDealsBodySection() {
            return this.dealsBodySection;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Body)) {
                return false;
            }
            Body body = (Body) other;
            return Intrinsics.m123810e(this.__typename, body.__typename) && Intrinsics.m123810e(this.dealsBodySection, body.dealsBodySection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dealsBodySection.hashCode();
        }

        @NotNull
        public String toString() {
            return "Body(__typename=" + this.__typename + ", dealsBodySection=" + this.dealsBodySection + ")";
        }
    }

    /* compiled from: DealsContentContainerGroup.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lih/r$b;", "", "", "__typename", "Lih/r$c;", "onShoppingProductCardSheetListContent", "<init>", "(Ljava/lang/String;Lih/r$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lih/r$c;", "()Lih/r$c;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ih.r$b, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnShoppingProductCardSheetListContent onShoppingProductCardSheetListContent;

        public Content(@NotNull String __typename, OnShoppingProductCardSheetListContent onShoppingProductCardSheetListContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onShoppingProductCardSheetListContent = onShoppingProductCardSheetListContent;
        }

        /* renamed from: a, reason: from getter */
        public final OnShoppingProductCardSheetListContent getOnShoppingProductCardSheetListContent() {
            return this.onShoppingProductCardSheetListContent;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.onShoppingProductCardSheetListContent, content.onShoppingProductCardSheetListContent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnShoppingProductCardSheetListContent onShoppingProductCardSheetListContent = this.onShoppingProductCardSheetListContent;
            return iHashCode + (onShoppingProductCardSheetListContent == null ? 0 : onShoppingProductCardSheetListContent.hashCode());
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", onShoppingProductCardSheetListContent=" + this.onShoppingProductCardSheetListContent + ")";
        }
    }

    /* compiled from: DealsContentContainerGroup.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lih/r$c;", "", "", "title", "", "Lih/r$a;", "body", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ih.r$c, reason: from toString */
    public static final /* data */ class OnShoppingProductCardSheetListContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Body> body;

        public OnShoppingProductCardSheetListContent(String str, List<Body> list) {
            this.title = str;
            this.body = list;
        }

        /* renamed from: a */
        public final List<Body> m103006a() {
            return this.body;
        }

        /* renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnShoppingProductCardSheetListContent)) {
                return false;
            }
            OnShoppingProductCardSheetListContent onShoppingProductCardSheetListContent = (OnShoppingProductCardSheetListContent) other;
            return Intrinsics.m123810e(this.title, onShoppingProductCardSheetListContent.title) && Intrinsics.m123810e(this.body, onShoppingProductCardSheetListContent.body);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<Body> list = this.body;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnShoppingProductCardSheetListContent(title=" + this.title + ", body=" + this.body + ")";
        }
    }

    public DealsContentContainerGroup(@NotNull Content content, @NotNull String contentId) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        this.content = content;
        this.contentId = contentId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Content getContent() {
        return this.content;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getContentId() {
        return this.contentId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealsContentContainerGroup)) {
            return false;
        }
        DealsContentContainerGroup dealsContentContainerGroup = (DealsContentContainerGroup) other;
        return Intrinsics.m123810e(this.content, dealsContentContainerGroup.content) && Intrinsics.m123810e(this.contentId, dealsContentContainerGroup.contentId);
    }

    public int hashCode() {
        return (this.content.hashCode() * 31) + this.contentId.hashCode();
    }

    @NotNull
    public String toString() {
        return "DealsContentContainerGroup(content=" + this.content + ", contentId=" + this.contentId + ")";
    }
}
