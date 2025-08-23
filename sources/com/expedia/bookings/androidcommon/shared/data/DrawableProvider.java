package com.expedia.bookings.androidcommon.shared.data;

import android.graphics.drawable.Drawable;
import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DrawableProvider.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0015\b\u0004\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;", "", "contentDescription", "", "<init>", "(Ljava/lang/String;)V", "getContentDescription", "()Ljava/lang/String;", "URLHolder", "ResIDHolder", "DrawableHolder", "Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider$DrawableHolder;", "Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider$ResIDHolder;", "Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider$URLHolder;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class DrawableProvider {
    public static final int $stable = 0;
    private final String contentDescription;

    /* compiled from: DrawableProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider$DrawableHolder;", "Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;", CarConstants.KEY_DRAWABLE, "Landroid/graphics/drawable/Drawable;", "contentDescription", "", "<init>", "(Landroid/graphics/drawable/Drawable;Ljava/lang/String;)V", "getDrawable", "()Landroid/graphics/drawable/Drawable;", "getContentDescription", "()Ljava/lang/String;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DrawableHolder extends DrawableProvider {
        public static final int $stable = 8;
        private final String contentDescription;

        @NotNull
        private final Drawable drawable;

        public /* synthetic */ DrawableHolder(Drawable drawable, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(drawable, (i14 & 2) != 0 ? null : str);
        }

        @Override // com.expedia.bookings.androidcommon.shared.data.DrawableProvider
        public String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final Drawable getDrawable() {
            return this.drawable;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DrawableHolder(@NotNull Drawable drawable, String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(drawable, "drawable");
            this.drawable = drawable;
            this.contentDescription = str;
        }
    }

    /* compiled from: DrawableProvider.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider$ResIDHolder;", "Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;", "id", "", "contentDescription", "", "<init>", "(ILjava/lang/String;)V", "getId", "()I", "getContentDescription", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ResIDHolder extends DrawableProvider {
        public static final int $stable = 0;
        private final String contentDescription;
        private final int id;

        public /* synthetic */ ResIDHolder(int i14, String str, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(i14, (i15 & 2) != 0 ? null : str);
        }

        public static /* synthetic */ ResIDHolder copy$default(ResIDHolder resIDHolder, int i14, String str, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                i14 = resIDHolder.id;
            }
            if ((i15 & 2) != 0) {
                str = resIDHolder.contentDescription;
            }
            return resIDHolder.copy(i14, str);
        }

        /* renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final ResIDHolder copy(int id4, String contentDescription) {
            return new ResIDHolder(id4, contentDescription);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResIDHolder)) {
                return false;
            }
            ResIDHolder resIDHolder = (ResIDHolder) other;
            return this.id == resIDHolder.id && Intrinsics.m123810e(this.contentDescription, resIDHolder.contentDescription);
        }

        @Override // com.expedia.bookings.androidcommon.shared.data.DrawableProvider
        public String getContentDescription() {
            return this.contentDescription;
        }

        public final int getId() {
            return this.id;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.id) * 31;
            String str = this.contentDescription;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "ResIDHolder(id=" + this.id + ", contentDescription=" + this.contentDescription + ")";
        }

        public ResIDHolder(int i14, String str) {
            super(str, null);
            this.id = i14;
            this.contentDescription = str;
        }
    }

    /* compiled from: DrawableProvider.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider$URLHolder;", "Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;", "url", "", "contentDescription", "isCenterInside", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getUrl", "()Ljava/lang/String;", "getContentDescription", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class URLHolder extends DrawableProvider {
        public static final int $stable = 0;
        private final String contentDescription;
        private final boolean isCenterInside;

        @NotNull
        private final String url;

        public /* synthetic */ URLHolder(String str, String str2, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? false : z14);
        }

        public static /* synthetic */ URLHolder copy$default(URLHolder uRLHolder, String str, String str2, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = uRLHolder.url;
            }
            if ((i14 & 2) != 0) {
                str2 = uRLHolder.contentDescription;
            }
            if ((i14 & 4) != 0) {
                z14 = uRLHolder.isCenterInside;
            }
            return uRLHolder.copy(str, str2, z14);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* renamed from: component2, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getIsCenterInside() {
            return this.isCenterInside;
        }

        @NotNull
        public final URLHolder copy(@NotNull String url, String contentDescription, boolean isCenterInside) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new URLHolder(url, contentDescription, isCenterInside);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof URLHolder)) {
                return false;
            }
            URLHolder uRLHolder = (URLHolder) other;
            return Intrinsics.m123810e(this.url, uRLHolder.url) && Intrinsics.m123810e(this.contentDescription, uRLHolder.contentDescription) && this.isCenterInside == uRLHolder.isCenterInside;
        }

        @Override // com.expedia.bookings.androidcommon.shared.data.DrawableProvider
        public String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            String str = this.contentDescription;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isCenterInside);
        }

        public final boolean isCenterInside() {
            return this.isCenterInside;
        }

        @NotNull
        public String toString() {
            return "URLHolder(url=" + this.url + ", contentDescription=" + this.contentDescription + ", isCenterInside=" + this.isCenterInside + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public URLHolder(@NotNull String url, String str, boolean z14) {
            super(str, null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.contentDescription = str;
            this.isCenterInside = z14;
        }
    }

    public /* synthetic */ DrawableProvider(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public String getContentDescription() {
        return this.contentDescription;
    }

    private DrawableProvider(String str) {
        this.contentDescription = str;
    }

    public /* synthetic */ DrawableProvider(String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, null);
    }
}
