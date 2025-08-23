package com.expedia.bookings.androidcommon.template.block;

import aw3.InterfaceC5604i;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.context.TemplateScreenContext;
import com.expedia.bookings.data.template.BlockInfo;
import com.expedia.bookings.platformfeatures.result.EGResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BlockSource.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J;\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/template/block/BlockSource;", "Lcom/expedia/bookings/androidcommon/template/block/Block;", "T", "", "Lcom/expedia/bookings/data/template/BlockInfo;", "info", "Lcom/expedia/bookings/androidcommon/template/context/TemplateScreenContext;", "context", "", "forceFetch", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "load", "(Lcom/expedia/bookings/data/template/BlockInfo;Lcom/expedia/bookings/androidcommon/template/context/TemplateScreenContext;Z)Law3/i;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface BlockSource<T extends Block> {

    /* compiled from: BlockSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ InterfaceC5604i load$default(BlockSource blockSource, BlockInfo blockInfo, TemplateScreenContext templateScreenContext, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
            }
            if ((i14 & 2) != 0) {
                templateScreenContext = null;
            }
            if ((i14 & 4) != 0) {
                z14 = false;
            }
            return blockSource.load(blockInfo, templateScreenContext, z14);
        }
    }

    @NotNull
    InterfaceC5604i<EGResult<T>> load(@NotNull BlockInfo info, TemplateScreenContext context, boolean forceFetch);
}
