package net.minecraftforge.client.model;

import com.google.common.base.Optional;
import com.moon.client.misc.MoonClass_cmn;

public interface IModelState {
    Optional<TRSRTransformation> apply(Optional<? extends MoonClass_cmn> part);
}
