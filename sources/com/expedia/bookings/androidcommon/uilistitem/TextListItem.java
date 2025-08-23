package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.androidcommon.uilistitem.UIListItem;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextListItem.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u00012\u00020\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0001\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/TextListItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/UIListItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", TextNodeElement.JSON_PROPERTY_TEXT, "", "getText", "()Ljava/lang/String;", "Lcom/expedia/bookings/androidcommon/uilistitem/TypographyListItem;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TextListItem extends UIListItem, StorefrontItem {

    /* compiled from: TextListItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static BlockViewType getBlockViewType(@NotNull TextListItem textListItem) {
            return UIListItem.DefaultImpls.getBlockViewType(textListItem);
        }
    }

    @NotNull
    String getText();
}
