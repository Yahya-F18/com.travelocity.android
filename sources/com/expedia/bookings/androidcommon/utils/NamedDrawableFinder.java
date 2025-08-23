package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.cars.utils.CarConstants;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NamedDrawableFinder.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0017\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\fJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0012\u0010\u0012\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0012\u0010\u0013\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0012\u0010\u0014\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getIconDrawableFromName", "Landroid/graphics/drawable/Drawable;", "drawableName", "", "getIconDrawableIdFromName", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "getMarkDrawableIdFromName", "getDrawableResource", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "iconObject", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "getIdentifier", "getIdentifierWithIconTextAppended", "getIdentifierWithMarkTextAppended", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class NamedDrawableFinder {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public NamedDrawableFinder(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final int getIdentifier(String drawableName) {
        return this.context.getResources().getIdentifier(drawableName, CarConstants.KEY_DRAWABLE, this.context.getPackageName());
    }

    private final int getIdentifierWithIconTextAppended(String drawableName) {
        String lowerCase;
        Resources resources = this.context.getResources();
        if (drawableName != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            lowerCase = drawableName.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        return resources.getIdentifier("icon__" + lowerCase, CarConstants.KEY_DRAWABLE, this.context.getPackageName());
    }

    private final int getIdentifierWithMarkTextAppended(String drawableName) {
        String lowerCase;
        Resources resources = this.context.getResources();
        if (drawableName != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            lowerCase = drawableName.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        return resources.getIdentifier(CarConstants.KEY_MARK + lowerCase, CarConstants.KEY_DRAWABLE, this.context.getPackageName());
    }

    public final DrawableResource.ResIdHolder getDrawableResource(Icon iconObject) {
        Integer iconDrawableIdFromName = getIconDrawableIdFromName(iconObject != null ? iconObject.getId() : null);
        if (iconDrawableIdFromName == null) {
            return null;
        }
        return new DrawableResource.ResIdHolder(iconDrawableIdFromName.intValue(), iconObject != null ? iconObject.getDescription() : null, false, 4, null);
    }

    public final Drawable getIconDrawableFromName(String drawableName) {
        Integer iconDrawableIdFromName = getIconDrawableIdFromName(drawableName);
        if (iconDrawableIdFromName != null) {
            return this.context.getDrawable(iconDrawableIdFromName.intValue());
        }
        return null;
    }

    public final Integer getIconDrawableIdFromName(String drawableName) {
        if (drawableName != null) {
            int identifier = getIdentifier(drawableName);
            int identifierWithIconTextAppended = getIdentifierWithIconTextAppended(drawableName);
            if (identifier != 0) {
                return Integer.valueOf(identifier);
            }
            if (identifierWithIconTextAppended != 0) {
                return Integer.valueOf(identifierWithIconTextAppended);
            }
        }
        return null;
    }

    public final Integer getMarkDrawableIdFromName(String drawableName) {
        if (drawableName != null) {
            int identifier = getIdentifier(drawableName);
            int identifierWithMarkTextAppended = getIdentifierWithMarkTextAppended(drawableName);
            if (identifier != 0) {
                return Integer.valueOf(identifier);
            }
            if (identifierWithMarkTextAppended != 0) {
                return Integer.valueOf(identifierWithMarkTextAppended);
            }
        }
        return null;
    }
}
